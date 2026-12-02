package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.server.level.ServerPlayer
import org.kukankazak.militarygames.server.gamemode.Game
import org.kukankazak.militarygames.server.gamemode.TeamState

interface ShopProductGiver {
  fun isGivenToInventory(): Boolean
  fun canBeBoughtInBulk(): Boolean
  fun giveToPlayer(player: ServerPlayer, game: Game, playersTeam: TeamState, quantity: Int)
}