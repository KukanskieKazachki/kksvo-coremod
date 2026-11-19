package org.kukankazak.militarygames.common.zones

import org.joml.Vector2d
import org.joml.Vector3d

class PolygonZone : Zone {
  val points: List<Vector2d> // Y is Z for each one here

  //
  // Points must be arranged clockwise. Last point connects to the first one. Y is **ignored** for
  // each vector. We use Vector3 instead of Vector2 to avoid confusion.
  //
  constructor(points: List<Vector3d>) {
    if (points.size < 3)
      throw IllegalArgumentException("Polygon must consist of at least 3 points")

    this.points = points.map { v -> Vector2d(v.x, v.z) }
  }

  private fun closestPointOnSegment(point: Vector2d, a: Vector2d, b: Vector2d): Vector2d {
    val abX = b.x - a.x
    val abY = b.y - a.y

    val lengthSquared = abX * abX + abY * abY

    // Handle degenerate segments (A == B).
    if (lengthSquared == 0.0) {
      return a
    }

    val t = (
      (point.x - a.x) * abX +
        (point.y - a.y) * abY
      ) / lengthSquared

    val clampedT = t.coerceIn(0.0, 1.0)

    return Vector2d(a.x + clampedT * abX, a.y + clampedT * abY)
  }

  private fun distanceSquaredToSegment(point: Vector2d, a: Vector2d, b: Vector2d): Double {
    val closest = closestPointOnSegment(point, a, b)
    return point.distanceSquared(closest)
  }

  override fun isPointInZone(x: Double, y: Double, z: Double): Boolean {
    // Y is ignored

    val epsilon = 1e-9
    val point2d = Vector2d(x, z)

    var inside = false

    for (i in points.indices) {
      val a = points[i]
      val b = points[(i + 1) % points.size]

      // A point on an edge is considered inside.
      if (distanceSquaredToSegment(point2d, a, b) <= epsilon * epsilon) {
        return true
      }

      // Check whether the edge intersects the horizontal ray.
      if ((a.y > point2d.y) != (b.y > point2d.y)) {
        val intersectionX = a.x +
          (point2d.y - a.y) * (b.x - a.x) / (b.y - a.y)

        if (point2d.x < intersectionX) {
          inside = !inside
        }
      }
    }

    return inside
  }

  override fun findClosestPointInZone(x: Double, y: Double, z: Double): Vector3d {
    // Y is ignored

    // The point itself is already the closest point.
    if (isPointInZone(x, y, z)) {
      return Vector3d(x, y, z)
    }

    val point2d = Vector2d(x, z)

    var closest = points[0]
    var minDistanceSquared = Double.POSITIVE_INFINITY

    for (i in points.indices) {
      val a = points[i]
      val b = points[(i + 1) % points.size]

      val candidate = closestPointOnSegment(point2d, a, b)
      val distanceSquared = point2d.distanceSquared(candidate)

      if (distanceSquared < minDistanceSquared) {
        minDistanceSquared = distanceSquared
        closest = candidate
      }
    }

    return Vector3d(closest.x, y, closest.y)
  }
}
