@file:OptIn(ExperimentalTime::class)

package org.kukankazak.militarygames.network.packets.s2c

import org.kukankazak.militarygames.client.data.game.ClientGameSyncData
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

data class SyncGameDataS2CPacket(
  val preparationEndAt: Instant
) {
  fun handleOnClient() {
    ClientGameSyncData.updateFromSyncPacket(this)
  }
}
