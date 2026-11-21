package org.kukankazak.militarygames.common.zones

import org.joml.Vector3d
import kotlin.math.max
import kotlin.math.min

class VerticalSliceZone(
  private val underlyingZone: Zone,
  private val beginY: Double,
  private val endY: Double
) : Zone {
  override fun isPointInZone(x: Double, y: Double, z: Double): Boolean {
    return this.beginY <= y && y <= this.endY &&
      this.underlyingZone.isPointInZone(x, y, z)
  }

  override fun findClosestPointInZone(
    x: Double,
    y: Double,
    z: Double
  ): Vector3d {
    val point = this.underlyingZone.findClosestPointInZone(x, y, z)

    return Vector3d(
      point.x,
      max(min(point.y, this.beginY), this.endY),
      point.z
    )
  }
}