package org.kukankazak.militarygames.network

data class HudData(
  val isOnCapturePoint: Boolean
)

object HudSyncState {
  @Volatile
  var snapshot: HudData? = null
    private set

  fun update(isOnCapturePoint: Boolean) {
    snapshot = HudData(isOnCapturePoint)
  }

  fun clear() {
    snapshot = null
  }
}
