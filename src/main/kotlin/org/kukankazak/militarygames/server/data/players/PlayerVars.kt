package org.kukankazak.militarygames.server.data.players

import org.kukankazak.militarygames.common.BEING_ON_CONTROL_POINT_REWARD_INTERVAL

data class PlayerVars(
  var isInsideCapturePoint: Boolean = false,
  var ticksUntilNextCaptureMsg: Int = 10,
  var ticksUntilNextCaptureReward: Int = BEING_ON_CONTROL_POINT_REWARD_INTERVAL
)
