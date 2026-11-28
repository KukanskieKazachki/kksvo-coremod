package org.kukankazak.militarygames.common

const val TOTAL_VICTORY_POINTS = 4000

const val BEING_ON_CONTROL_POINT_REWARD = 10
const val BEING_ON_CONTROL_POINT_REWARD_INTERVAL = 10 * 20 // In game ticks

const val PLAYER_KILL_REWARD = 20

const val TEAM_INCOME_INTERVAL = 60 * 20 // In game ticks

const val INITIAL_TEAM_BUDGET = 1_000_000.0
const val INITIAL_TEAM_INCOME =    25_000.0

data class TeamIncomeStep(
  val pointsThreshold: Int,
  val income: Double,
  val messages: Array<String>
) {
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false

    other as TeamIncomeStep

    if (pointsThreshold != other.pointsThreshold) return false
    if (income != other.income) return false
    if (!messages.contentEquals(other.messages)) return false

    return true
  }

  override fun hashCode(): Int {
    var result = pointsThreshold
    result = 31 * result + income.hashCode()
    result = 31 * result + messages.contentHashCode()
    return result
  }
}

val TEAM_INCOME_STAGES: Array<TeamIncomeStep> = arrayOf(
  TeamIncomeStep(1500, 30_000.0, arrayOf("militarygames.income_stages.1")),
  TeamIncomeStep(1000, 35_000.0, arrayOf("militarygames.income_stages.2")),
  TeamIncomeStep( 500, 45_000.0, arrayOf("militarygames.income_stages.3")),
  TeamIncomeStep( 250, 60_000.0, arrayOf("militarygames.income_stages.4"))
)
