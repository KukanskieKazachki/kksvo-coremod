package org.kukankazak.militarygames.server

import net.minecraft.world.entity.player.Player
import org.kukankazak.militarygames.common.zones.Zone

class InterestPoint(
  private val zone: Zone
) {
  fun isPlayerOnPoint(player: Player): Boolean {
    val playerPos = player.position()

    return this.zone.isPointInZone(playerPos.x, playerPos.y, playerPos.z)
  }
}