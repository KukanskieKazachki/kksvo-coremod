package org.kukankazak.militarygames.common.zones

/**
 * Represents a zone that is combination of all given zones. E.g. point is considered inside this
 * zone if point is inside ANY of zones passed to the constructor.
 */
class CollectionZone(private val zones: Collection<Zone>) : Zone {
  override fun isPointInZone(x: Double, y: Double, z: Double): Boolean {
    for (zone in zones) {
      if (zone.isPointInZone(x, y, z))
        return true;
    }

    return false;
  }
}
