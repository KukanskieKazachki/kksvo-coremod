package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.nbt.CompoundTag
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.item.ItemStack
import net.minecraftforge.registries.ForgeRegistries
import org.kukankazak.militarygames.server.gamemode.Game
import org.kukankazak.militarygames.server.gamemode.TeamState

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
  ) {
    val item = ForgeRegistries.ITEMS.getValue(this.itemId)
      ?: throw IllegalStateException("item ${this.itemId} does not exist")

    val itemStack = ItemStack(item, 1)
    itemStack.tag = this.nbtCompound

    if (quantity == 1) {
      player.addItem(itemStack)
      return
    }

    val maxStackSize = itemStack.maxStackSize
    val fullStacksCount = quantity.floorDiv(maxStackSize)
    val lastStackSize = quantity % maxStackSize

    repeat(fullStacksCount) { player.addItem(itemStack.copyWithCount(maxStackSize)) }
    if (lastStackSize > 0)
      player.addItem(itemStack.copyWithCount(lastStackSize))
  }
}
