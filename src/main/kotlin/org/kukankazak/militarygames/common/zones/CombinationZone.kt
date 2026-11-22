package org.kukankazak.militarygames.common.zones

import org.joml.Vector3d

/**
 * Represents a zone that is combination of all given zones. E.g. point is considered inside this
 * zone if point is inside ANY of zones passed to the constructor.
 */
class CombinationZone : Zone {
  val zones: Collection<Zone>

  constructor(zones: Collection<Zone>) {
    if (zones.isEmpty())
      throw IllegalArgumentException("Empty collection passed to CombinationZone constructor")

    this.zones = zones
  }

  override fun isPointInZone(x: Double, y: Double, z: Double): Boolean {
    for (zone in zones) {
      if (zone.isPointInZone(x, y, z))
        return true;
    }

    return false
  }

  override fun findClosestBorderPoint(x: Double, y: Double, z: Double): Vector3d {
    TODO()
  }
}
