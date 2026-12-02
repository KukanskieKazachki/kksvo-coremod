package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.server.level.ServerPlayer
import org.kukankazak.militarygames.network.packets.s2c.ShopPurchaseResponseS2CPacket
import org.kukankazak.militarygames.server.gamemode.Game
import org.kukankazak.militarygames.server.gamemode.TeamState

interface ShopProductGiver {
  fun isGivenToInventory(): Boolean
  fun canBeBoughtInBulk(): Boolean
  fun giveToPlayer(player: ServerPlayer, game: Game, playersTeam: TeamState, quantity: Int):
    ShopPurchaseResponseS2CPacket
}