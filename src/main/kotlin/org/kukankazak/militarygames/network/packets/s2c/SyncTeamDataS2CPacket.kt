package org.kukankazak.militarygames.network.packets.s2c

import org.kukankazak.militarygames.client.data.teams.ClientTeamSyncData
import org.kukankazak.militarygames.common.TeamSide

data class SyncTeamDataS2CPacket(
  val teamSide: TeamSide,
  val balance: Double
) {
  fun handleOnClient() {
    ClientTeamSyncData.updateFromSyncPacket(this)
  }
}
