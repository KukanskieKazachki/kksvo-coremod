package org.kukankazak.militarygames.client.data.players

import org.kukankazak.militarygames.network.packets.s2c.SyncPlayerDataS2CPacket

object ClientPlayerSyncData {
  @Volatile
  var isInsideCapturePoint: Boolean = false

  fun updateFromSyncPacket(packet: SyncPlayerDataS2CPacket) {
    this.isInsideCapturePoint = packet.isOnCapturePoint
  }
}
