package org.kukankazak.militarygames.network.packets.s2c

import org.kukankazak.militarygames.client.data.players.ClientPlayerSyncData

data class SyncPlayerDataS2CPacket(
  val isOnCapturePoint: Boolean
) {
  fun handleOnClient() {
    ClientPlayerSyncData.updateFromSyncPacket(this)
  }
}
