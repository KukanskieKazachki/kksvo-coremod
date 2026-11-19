package org.kukankazak.militarygames.common

enum class TeamSide(val teamId: String) {
  OFFENSE("offense"),
  DEFENSE("defense");

  fun getOpposite(): TeamSide {
    return when(this) {
      OFFENSE -> DEFENSE
      DEFENSE -> OFFENSE
    }
  }
}