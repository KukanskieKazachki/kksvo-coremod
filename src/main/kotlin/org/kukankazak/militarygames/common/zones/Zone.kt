package org.kukankazak.militarygames.common.zones

import org.joml.Vector3d
import kotlin.math.sqrt

/**
 * Zone is some part of 3D space.
 */
interface Zone {
  //
  // Checks if given point is placed inside this zone
  //
  fun isPointInZone(x: Double, y: Double, z: Double): Boolean;

  //
  // Finds a 3D point inside this zone closest to the given point
  //
  fun findClosestBorderPoint(x: Double, y: Double, z: Double): Vector3d

  fun findClosestPointInside(x: Double, y: Double, z: Double, margin: Double): Vector3d {
    require(margin >= 0.0)

    if (isPointInZone(x, y, z)) {
      return Vector3d(x, y, z)
    }

    // Find the closest point on the zone boundary.
    val boundary = findClosestBorderPoint(x, y, z)

    // Calculate the direction towards the zone interior.
    val dx = boundary.x - x
    val dy = boundary.y - y
    val dz = boundary.z - z
    val distance = kotlin.math.sqrt(dx * dx + dy * dy + dz * dz)

    if (distance == 0.0 || margin == 0.0) {
      return boundary
    }

    val dirX = dx / distance
    val dirY = dy / distance
    val dirZ = dz / distance

    // Try the requested offset, reducing it if necessary.
    var offset = margin

    repeat(32) {
      val candidateX = boundary.x + dirX * offset
      val candidateY = boundary.y + dirY * offset
      val candidateZ = boundary.z + dirZ * offset

      if (isPointInZone(candidateX, candidateY, candidateZ)) {
        return Vector3d(candidateX, candidateY, candidateZ)
      }

      offset *= 0.5
    }

    return boundary
  }

  fun findClosestPointOutside(x: Double, y: Double, z: Double, offset: Double): Vector3d {
    require(offset > 0.0 && offset.isFinite()) {
      "Offset must be positive and finite"
    }

    if (!isPointInZone(x, y, z)) {
      return Vector3d(x, y, z)
    }

    val border = findClosestBorderPoint(x, y, z)

    // Direction from the original point towards the border.
    // This is the outward direction.
    val dx = border.x - x
    val dy = border.y - y
    val dz = border.z - z

    val lengthSquared = dx * dx + dy * dy + dz * dz

    if (lengthSquared < 1.0E-24)
      return Vector3d(x, y, z)

    val inverseLength = 1.0 / sqrt(lengthSquared)

    // Move beyond the border.
    val result = Vector3d(
      border.x + dx * inverseLength * offset,
      border.y + dy * inverseLength * offset,
      border.z + dz * inverseLength * offset
    )

    check(!isPointInZone(result.x, result.y, result.z)) {
      "Failed to find an outside point. The offset might be too small."
    }

    return result
  }
}
