package org.kukankazak.militarygames.common.zones

import org.joml.Vector3d
import kotlin.math.max
import kotlin.math.min

class CubicZone : Zone {
  val beginX: Double
  val beginY: Double
  val beginZ: Double
  val endX: Double
  val endY: Double
  val endZ: Double

  //
  // Range is inclusive
  //
  constructor(x1: Double, y1: Double, z1: Double, x2: Double, y2: Double, z2: Double) {
    this.beginX = min(x1, x2)
    this.beginY = min(y1, y2)
    this.beginZ = min(z1, z2)
    this.endX = max(x1, x2)
    this.endY = max(y1, y2)
    this.endZ = max(z1, z2)
  }

  override fun isPointInZone(x: Double, y: Double, z: Double): Boolean {
    return this.beginX <= x && x <= this.endX &&
      this.beginY <= y && y <= this.endY &&
      this.beginZ <= z && z <= this.endZ
  }

  override fun findClosestBorderPoint(x: Double, y: Double, z: Double): Vector3d {
    val closestX = x.coerceIn(beginX, endX)
    val closestY = y.coerceIn(beginY, endY)
    val closestZ = z.coerceIn(beginZ, endZ)

    // If the point is outside, clamping gives the closest border point.
    if (closestX != x || closestY != y || closestZ != z) {
      return Vector3d(closestX, closestY, closestZ)
    }

    // The point is inside. Find its closest face.
    val distances = doubleArrayOf(
      x - beginX,
      endX - x,
      y - beginY,
      endY - y,
      z - beginZ,
      endZ - z
    )

    return when (distances.indices.minBy { distances[it] }) {
      0 -> Vector3d(beginX, y, z)
      1 -> Vector3d(endX, y, z)
      2 -> Vector3d(x, beginY, z)
      3 -> Vector3d(x, endY, z)
      4 -> Vector3d(x, y, beginZ)
      else -> Vector3d(x, y, endZ)
    }
  }
}