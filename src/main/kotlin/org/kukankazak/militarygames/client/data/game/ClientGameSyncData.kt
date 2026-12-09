@file:OptIn(ExperimentalTime::class)

package org.kukankazak.militarygames.client.data.game

import org.kukankazak.militarygames.network.packets.s2c.SyncGameDataS2CPacket
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

object ClientGameSyncData {
  @Volatile
  var preparationEndAt: Instant = Clock.System.now()

  fun updateFromSyncPacket(packet: SyncGameDataS2CPacket) {
    this.preparationEndAt = packet.preparationEndAt
  }
}