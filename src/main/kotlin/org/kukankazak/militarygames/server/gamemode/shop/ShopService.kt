package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerPlayer
import org.kukankazak.militarygames.common.shop.ShopItem
import org.kukankazak.militarygames.network.NetworkController
import org.kukankazak.militarygames.network.packets.s2c.ShopSetErrorStringS2CPacket
import org.kukankazak.militarygames.server.ServerMod

object ShopService {
  fun processItemPurchase(player: ServerPlayer, item: ShopItem, quantity: Int) {
    if (quantity <= 0)
      return

    val game = ServerMod.theGame ?: return

    game.getServer().execute {
      val team = game.getPlayersTeam(player ) ?: return@execute

      val totalCost = item.cost * quantity
      if (team.money < totalCost) {
        NetworkController.sendPacketToPlayer(player, ShopSetErrorStringS2CPacket(
          Component.translatable("militarygames.shop.not_enough_money_text")))
        return@execute
      }

      val giver = ShopProductGivers.getGiverByItemId(item.id)
      if (giver == null) {
        NetworkController.sendPacketToPlayer(player, ShopSetErrorStringS2CPacket(
          Component.literal("Product not found on the server")))
        return@execute
      }

      if (!giver.canBeBoughtInBulk() && quantity != 1) {
        NetworkController.sendPacketToPlayer(player, ShopSetErrorStringS2CPacket(
          Component.literal("Vehicles cannot be bought in a bulk")))
        return@execute
      }

      team.money -= totalCost
      giver.giveToPlayer(player, game, team, quantity)

      var translationKey = "militarygames.shop.successful_purchase."
      translationKey += if (giver.isGivenToInventory()) { "inventory." } else { "spawned." }
      translationKey += if (quantity == 1) { "single" } else { "multiple" }

      NetworkController.sendPacketToPlayer(player, ShopSetErrorStringS2CPacket(
        Component.translatable(translationKey).withStyle(ChatFormatting.GREEN)))
    }
  }
}
