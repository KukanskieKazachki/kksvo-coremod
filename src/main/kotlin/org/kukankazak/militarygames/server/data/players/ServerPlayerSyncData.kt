package org.kukankazak.militarygames.server.data.players

import org.kukankazak.militarygames.network.packets.s2c.SyncPlayerDataS2CPacket
import java.util.UUID

class ServerPlayerSyncData(
  val playerUUID: UUID
) {
  var isInsideCapturePoint: Boolean = false
    set(value) {
      if (field != value)
        this.isDirty = true
      field = value
    }

  var isCanUseShop: Boolean = false
    set(value) {
      if (field != value)
        this.isDirty = true
      field = value
    }

  // Automatically set to true when any field changes
  var isDirty: Boolean = false

  fun toSyncPacket(): SyncPlayerDataS2CPacket {
    return SyncPlayerDataS2CPacket(
      isOnCapturePoint = this.isInsideCapturePoint,
      isCanUseShop = this.isCanUseShop
    )
  }
}
