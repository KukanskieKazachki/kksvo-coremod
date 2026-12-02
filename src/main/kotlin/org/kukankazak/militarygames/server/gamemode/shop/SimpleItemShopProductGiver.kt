package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.ChatFormatting
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.item.ItemStack
import net.minecraftforge.registries.ForgeRegistries
import org.kukankazak.militarygames.network.packets.s2c.ShopPurchaseResponseS2CPacket
import org.kukankazak.militarygames.server.gamemode.Game
import org.kukankazak.militarygames.server.gamemode.TeamState
import kotlin.math.min

class SimpleItemShopProductGiver(
  private val itemId: ResourceLocation,
  private val nbtCompound: CompoundTag = CompoundTag()
) : ShopProductGiver {
  override fun isGivenToInventory(): Boolean = true
  override fun canBeBoughtInBulk(): Boolean = true

  override fun giveToPlayer(
    player: ServerPlayer,
    game: Game,
    playersTeam: TeamState,
    quantity: Int
  ): ShopPurchaseResponseS2CPacket {
    val item = ForgeRegistries.ITEMS.getValue(this.itemId)
      ?: return ShopPurchaseResponseS2CPacket(
        false,
        Component.translatable("militarygames.shop.purchase_response.failure.invalid_mc_item_id")
          .withStyle(ChatFormatting.RED)
      )

    val templateItemStack = ItemStack(item, 1)
    templateItemStack.tag = this.nbtCompound

    if (quantity == 1) {
      // We can use the template straightaway

      val success = player.addItem(templateItemStack)

      if (!success) {
        return ShopPurchaseResponseS2CPacket(
          false,
          Component.translatable("militarygames.shop.purchase_response.failure.no_inventory_space")
            .withStyle(ChatFormatting.RED)
        )
      }

      return ShopPurchaseResponseS2CPacket(
        true,
        Component.translatable("militarygames.shop.purchase_response.success.inventory.single")
          .withStyle(ChatFormatting.GREEN)
      )
    }

    //
    // Requires shitty shenanigans!!
    //

    val success = this.giveMultipleItemsToPlayerSafe(player, templateItemStack, quantity)
    if (!success) {
      return ShopPurchaseResponseS2CPacket(
        false,
        Component.translatable("militarygames.shop.purchase_response.failure.no_inventory_space")
          .withStyle(ChatFormatting.RED)
      )
    }

    return ShopPurchaseResponseS2CPacket(
      true,
      Component.translatable("militarygames.shop.purchase_response.success.inventory.multiple")
        .withStyle(ChatFormatting.GREEN)
    )
  }

  private fun giveMultipleItemsToPlayerSafe(player: ServerPlayer, template: ItemStack, quantity: Int): Boolean {
    val maxStackSize = template.maxStackSize
    if (maxStackSize <= 0)
      return false

    val inventory = player.inventory
    var canTakeAtMostItems = 0

    fun getSlotCapacityForTheItem(slotId: Int): Int {
      val dest = inventory.getItem(slotId)
      if (dest.isEmpty)
        return template.maxStackSize

      if (!ItemStack.isSameItemSameTags(dest, template) || !dest.isStackable)
        return 0

      val slotMaxStackSize = min(dest.maxStackSize, template.maxStackSize)
      return slotMaxStackSize - dest.count
    }

    fun checkSlot(slotId: Int) {
      val capacity = getSlotCapacityForTheItem(slotId)
      if (capacity > 0) {
        canTakeAtMostItems += capacity
      }
    }

    for (i in inventory.items.indices)
      checkSlot(i)

    if (canTakeAtMostItems < quantity)
      return false

    // We can safely give all the items I hope

    var remaining = quantity
    while (remaining > 0) {
      val thisStackSize = min(remaining, maxStackSize)
      remaining -= thisStackSize
      player.addItem(template.copyWithCount(thisStackSize))
    }

    return true
  }
}
