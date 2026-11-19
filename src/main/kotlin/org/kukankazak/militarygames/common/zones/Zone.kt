package org.kukankazak.militarygames.common.zones

/**
 * Zone is some part of 3D space.
 */
interface Zone {
  // Checks if given point is placed inside this zone
  fun isPointInZone(x: Double, y: Double, z: Double): Boolean;
}
