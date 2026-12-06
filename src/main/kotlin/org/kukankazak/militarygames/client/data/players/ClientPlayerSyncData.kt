package org.kukankazak.militarygames.client.data.players

import org.kukankazak.militarygames.network.packets.s2c.SyncPlayerDataS2CPacket

object ClientPlayerSyncData {
  @Volatile
  var isInsideCapturePoint: Boolean = false

  @Volatile
  var isCanUseShop: Boolean = false

  fun updateFromSyncPacket(packet: SyncPlayerDataS2CPacket) {
    this.isInsideCapturePoint = packet.isOnCapturePoint
    this.isCanUseShop = packet.isCanUseShop
  }
}
