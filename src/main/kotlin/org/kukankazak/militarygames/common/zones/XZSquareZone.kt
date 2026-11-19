package org.kukankazak.militarygames.common.zones

import kotlin.math.max
import kotlin.math.min

class XZSquareZone : Zone {
  private val beginX: Double
  private val beginZ: Double
  private val endX: Double
  private val endZ: Double

  constructor(x1: Double, z1: Double, x2: Double, z2: Double) {
    this.beginX = min(x1, x2)
    this.beginZ = min(z1, z2)
    this.endX = max(x1, x2)
    this.endZ = max(z1, z2)
  }

  override fun isPointInZone(x: Double, y: Double, z: Double): Boolean {
    // Y is ignored

    return this.beginX < x && x < this.endX &&
      this.beginZ < z && z < this.endZ
  }
}
