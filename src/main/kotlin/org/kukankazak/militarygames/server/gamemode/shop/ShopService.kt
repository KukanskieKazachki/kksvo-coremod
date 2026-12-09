package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.ChatFormatting
import net.minecraft.client.resources.sounds.Sound
import net.minecraft.network.chat.Component
import net.minecraft.network.protocol.game.ClientboundSoundPacket
import net.minecraft.server.level.ServerPlayer
import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundSource
import net.minecraftforge.registries.RegistryObject
import org.kukankazak.militarygames.common.shop.ShopItem
import org.kukankazak.militarygames.common.sounds.ModSounds
import org.kukankazak.militarygames.network.NetworkController
import org.kukankazak.militarygames.network.packets.s2c.ShopPurchaseResponseS2CPacket
import org.kukankazak.militarygames.server.ServerMod
import java.text.DecimalFormat
import java.util.Locale
import kotlin.collections.setOf

object ShopService {
  fun processItemPurchase(player: ServerPlayer, item: ShopItem, quantity: Int) {
    if (quantity <= 0)
      return

    val game = ServerMod.theGame ?: return

    game.getServer().execute {
      val team = game.getPlayersTeam(player) ?: return@execute

      if (!team.shopZone.isPointInZone(player.x, player.y, player.z)) {
        NetworkController.sendPacketToPlayer(player, ShopPurchaseResponseS2CPacket(
          false,
          Component.translatable("militarygames.shop.purchase_response.failure.outside_shop_zone")
            .withStyle(ChatFormatting.RED))
        )
        return@execute
      }

      if (!item.teams.contains(team.teamSide)) {
        NetworkController.sendPacketToPlayer(player, ShopPurchaseResponseS2CPacket(
          false,
          Component.translatable("militarygames.shop.purchase_response.failure.invalid_team")
            .withStyle(ChatFormatting.RED))
        )
        return@execute
      }

      val totalCost = item.cost * quantity
      if (team.money < totalCost) {
        NetworkController.sendPacketToPlayer(player, ShopPurchaseResponseS2CPacket(
          false,
          Component.translatable("militarygames.shop.purchase_response.failure.not_enough_money")
            .withStyle(ChatFormatting.RED))
        )
        return@execute
      }

      val giver = ShopProductGivers.getGiverByItemId(item.id)
      if (giver == null) {
        NetworkController.sendPacketToPlayer(player, ShopPurchaseResponseS2CPacket(
          false,
          Component.translatable("militarygames.shop.purchase_response.failure.invalid_shop_item_id")
            .withStyle(ChatFormatting.RED))
        )
        return@execute
      }

      if (!giver.canBeBoughtInBulk() && quantity != 1) {
        NetworkController.sendPacketToPlayer(player, ShopPurchaseResponseS2CPacket(
          false,
          Component.translatable("militarygames.shop.purchase_response.failure.bulk_not_available")
            .withStyle(ChatFormatting.RED))
        )
        return@execute
      }

      val response = giver.giveToPlayer(player, game, team, quantity)
      if (response.isSuccess)
        team.money -= totalCost

      player.inventoryMenu.broadcastChanges()

      if (player.containerMenu !== player.inventoryMenu) {
        player.containerMenu.broadcastChanges()
      }

      NetworkController.sendPacketToPlayer(player, response)

      if (response.isSuccess) {
        fun broadcastVehicleSpawnSound(sound: RegistryObject<SoundEvent>) {
          game.getServer().overworld().playSound(
            null,
            team.vehiclesSpawnPos.x, team.vehiclesSpawnPos.y, team.vehiclesSpawnPos.z,
            sound.get(),
            SoundSource.PLAYERS,
            1.0f, 1.0f
          )
        }

        if (item.id in setOf("abrams", "t90a"))
          broadcastVehicleSpawnSound(ModSounds.DULO)
        else if (item.id in setOf("lav150"))
          broadcastVehicleSpawnSound(ModSounds.CADILLAC)

        val message = Component.translatable(
          "militarygames.shop_purchase_message." + if (quantity == 1) { "single" } else { "multiple" },
          player.name, item.getNameComponent(), DecimalFormat.getCurrencyInstance(Locale.US).format(totalCost), quantity
        )
        team.getPlayers().forEach { it.sendSystemMessage(message) }
      }
    }
  }
}
