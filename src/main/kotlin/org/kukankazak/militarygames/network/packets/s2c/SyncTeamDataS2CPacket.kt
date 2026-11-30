package org.kukankazak.militarygames.network.packets.s2c

import org.kukankazak.militarygames.client.data.teams.ClientTeamSyncData

data class SyncTeamDataS2CPacket(
  val balance: Double
) {
  fun handleOnClient() {
    ClientTeamSyncData.updateFromSyncPacket(this)
  }
}
