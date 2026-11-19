package org.kukankazak.militarygames.common

const val TOTAL_VICTORY_POINTS = 4000

const val BEING_ON_CONTROL_POINT_REWARD = 10
const val BEING_ON_CONTROL_POINT_REWARD_INTERVAL = 10 * 20 // In game ticks

const val PLAYER_KILL_REWARD = 20

const val TEAM_INCOME_INTERVAL = 60 * 20 // In game ticks

const val INITIAL_TEAM_BUDGET = 10_000_000_000L
const val INITIAL_TEAM_INCOME =    100_000_000L

data class TeamIncomeStep(
  val pointsThreshold: Int,
  val income: Long,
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
  TeamIncomeStep(1500,   200_000_000L, arrayOf("militarygames.income_stages.1")),
  TeamIncomeStep(1000,   400_000_000L, arrayOf("militarygames.income_stages.2")),
  TeamIncomeStep( 500,   800_000_000L, arrayOf("militarygames.income_stages.3")),
  TeamIncomeStep( 250, 1_500_000_000L, arrayOf("militarygames.income_stages.4"))
)
