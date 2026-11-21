package org.kukankazak.militarygames.server.gamemode

data class TempPlayerData(
  var isInsideCapturePoint: Boolean = false,
  var ticksUntilNextCaptureMsg: Int = 10
)
