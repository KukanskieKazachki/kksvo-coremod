package org.kukankazak.militarygames.server.data.teams

import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.network.packets.s2c.SyncTeamDataS2CPacket

class ServerTeamSyncData(
  val teamSide: TeamSide
) {
  var balance: Double = 0.0
    set(value) {
      if (field != value)
        this.isDirty = true
      field = value
    }

  // Set to true when any field changes
  var isDirty: Boolean = false

  fun toSyncPacket(): SyncTeamDataS2CPacket {
    return SyncTeamDataS2CPacket(
      teamSide = this.teamSide,
      balance = this.balance
    )
  }
}
