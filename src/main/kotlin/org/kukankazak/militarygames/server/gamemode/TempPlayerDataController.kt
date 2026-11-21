package org.kukankazak.militarygames.server.gamemode

import net.minecraft.world.entity.player.Player
import java.util.UUID

object TempPlayerDataController {
  private val map = mutableMapOf<UUID, TempPlayerData>()

  fun getPlayerData(player: Player): TempPlayerData {
    return this.map.getOrPut(player.uuid, ::TempPlayerData)
  }

  fun onPlayerDisconnect(player: Player) {
    this.map.remove(player.uuid)
  }
}
