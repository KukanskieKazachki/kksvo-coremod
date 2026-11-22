package org.kukankazak.militarygames.common.zones

import org.joml.Vector3d
import kotlin.math.max
import kotlin.math.min

class RectangleZone : Zone {
  val beginX: Double
  val beginZ: Double
  val endX: Double
  val endZ: Double

  //
  // Range is inclusive
  //
  constructor(x1: Double, z1: Double, x2: Double, z2: Double) {
    this.beginX = min(x1, x2)
    this.beginZ = min(z1, z2)
    this.endX = max(x1, x2)
    this.endZ = max(z1, z2)
  }

  override fun isPointInZone(x: Double, y: Double, z: Double): Boolean {
    // Y is ignored

    return this.beginX <= x && x <= this.endX &&
      this.beginZ <= z && z <= this.endZ
  }

  override fun findClosestBorderPoint(x: Double, y: Double, z: Double): Vector3d {
    val closestX = x.coerceIn(beginX, endX)
    val closestZ = z.coerceIn(beginZ, endZ)

    // Outside the rectangle: clamp to its closest edge or corner.
    if (closestX != x || closestZ != z) {
      return Vector3d(closestX, y, closestZ)
    }

    // Inside the rectangle: find the nearest of its four sides.
    val distances = doubleArrayOf(
      x - beginX,
      endX - x,
      z - beginZ,
      endZ - z
    )

    return when (distances.indices.minBy { distances[it] }) {
      0 -> Vector3d(beginX, y, z)
      1 -> Vector3d(endX, y, z)
      2 -> Vector3d(x, y, beginZ)
      else -> Vector3d(x, y, endZ)
    }
  }
}
