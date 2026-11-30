package org.kukankazak.militarygames.server.data.players

import net.minecraft.world.entity.player.Player
import java.util.UUID

object PlayerDataController {
  private val varsMap = mutableMapOf<UUID, PlayerVars>()
  private val syncDataMap = mutableMapOf<UUID, ServerPlayerSyncData>()

  fun getPlayerVars(player: Player): PlayerVars {
    return this.varsMap.getOrPut(player.uuid, ::PlayerVars)
  }

  fun getPlayerSyncData(player: Player): ServerPlayerSyncData {
    return this.syncDataMap.getOrPut(player.uuid) { ServerPlayerSyncData(player.uuid) }
  }

  fun getAllDirtySyncDataEntries(): List<ServerPlayerSyncData> {
    return this.syncDataMap.values.filter { it.isDirty }
  }

  fun onPlayerDisconnect(player: Player) {
    this.varsMap.remove(player.uuid)
  }
}
