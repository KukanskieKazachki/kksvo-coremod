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

  override fun findClosestPointInZone(x: Double, y: Double, z: Double): Vector3d {
    return Vector3d(
      min(max(x, this.beginX), this.endX),
      min(max(y, this.beginY), this.endY),
      min(max(z, this.beginZ), this.endZ)
    )
  }
}