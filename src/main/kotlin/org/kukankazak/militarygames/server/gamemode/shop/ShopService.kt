package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerPlayer
import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.common.shop.ShopItem
import org.kukankazak.militarygames.network.NetworkController
import org.kukankazak.militarygames.network.packets.s2c.ShopPurchaseResponseS2CPacket
import org.kukankazak.militarygames.server.ServerMod

object ShopService {
  fun processItemPurchase(player: ServerPlayer, item: ShopItem, quantity: Int) {
    if (quantity <= 0)
      return

    val game = ServerMod.theGame ?: return

    game.getServer().execute {
      val team = game.getPlayersTeam(player) ?: return@execute

      val shopZone = if (team.teamSide == TeamSide.OFFENSE) { game.teamOffenseShopZone } else { game.teamDefenseShopZone }
      if (!shopZone.isPointInZone(player.x, player.y, player.z)) {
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

      NetworkController.sendPacketToPlayer(player, response)
    }
  }
}
