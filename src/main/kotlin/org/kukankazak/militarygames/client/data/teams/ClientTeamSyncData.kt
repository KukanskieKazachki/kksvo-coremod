package org.kukankazak.militarygames.client.data.teams

import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.network.packets.s2c.SyncTeamDataS2CPacket

object ClientTeamSyncData {
  @Volatile
  var teamSide: TeamSide = TeamSide.OFFENSE

  @Volatile
  var balance: Double = 0.0

  fun updateFromSyncPacket(packet: SyncTeamDataS2CPacket) {
    this.teamSide = packet.teamSide
    this.balance = packet.balance
  }
}
