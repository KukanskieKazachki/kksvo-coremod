@file:OptIn(ExperimentalTime::class)

package org.kukankazak.militarygames.server.data.game

import org.kukankazak.militarygames.network.packets.s2c.SyncGameDataS2CPacket
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

class ServerGameSyncData {
  var preparationEndAt: Instant = Clock.System.now()
    set(value) {
      if (field != value)
        this.isDirty = true
      field = value
    }

  // Set to true when any field changes
  var isDirty: Boolean = false

  fun toSyncPacket(): SyncGameDataS2CPacket {
    return SyncGameDataS2CPacket(
      preparationEndAt = this.preparationEndAt
    )
  }
}
