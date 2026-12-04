package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.server.level.ServerPlayer
import org.kukankazak.militarygames.network.packets.s2c.ShopPurchaseResponseS2CPacket
import org.kukankazak.militarygames.server.gamemode.KKGame
import org.kukankazak.militarygames.server.gamemode.KKTeam

interface ShopProductGiver {
  fun isGivenToInventory(): Boolean
  fun canBeBoughtInBulk(): Boolean
  fun giveToPlayer(player: ServerPlayer, game: KKGame, playersTeam: KKTeam, quantity: Int):
    ShopPurchaseResponseS2CPacket
}