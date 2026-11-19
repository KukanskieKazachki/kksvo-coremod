package org.kukankazak.militarygames.server

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.server.bossevents.CustomBossEvent
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.common.zones.XZSquareZone

// This class represent an active game and its state
class ActiveGame {
  private val server: MinecraftServer
  private var teams: Array<SVOTeam> = Array(2) { SVOTeam() }
  private var interestPoint: InterestPoint = InterestPoint(
    XZSquareZone(
      10.0, 10.0,
      20.0, 20.0
    )
  )
  private val bossbar: CustomBossEvent

  constructor(server: MinecraftServer) {
    this.server = server

    this.teams[0].initializeVanillaTeam(this.server)

    this.bossbar = this.server.customBossEvents.create(
      ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "game_progress"),
      Component.empty()
    )

//    for (team in this.teams)
//      team.victoryPoints = VICTORY_POINTS_BANK/2
  }

  fun giveVictoryPoints(teamIndex: Int, points: Int) {
    if (teamIndex != 0 && teamIndex != 1)
      throw IllegalArgumentException("invalid team index")

    val otherTeamIndex = if (teamIndex == 0) { 1 } else { 0 }

    this.teams[teamIndex].victoryPoints += points
    this.teams[otherTeamIndex].victoryPoints -= points
  }

  fun updateGameBar() {
    this.bossbar.name = Component.empty()
      .withStyle(ChatFormatting.BOLD)
      .append(
        Component.literal("Россия")
          .withStyle(ChatFormatting.DARK_GREEN)
      )
      .append(
        "   "
      )
      .append(
        Component.literal(this.teams[0].victoryPoints.toString())
          .withStyle(ChatFormatting.DARK_GREEN)
      )
      .append(
        Component.literal(" - ")
          .withStyle(ChatFormatting.WHITE)
      )
      .append(
        Component.literal(this.teams[1].victoryPoints.toString())
          .withStyle(ChatFormatting.BLUE)
      )
      .append(
        "   "
      )
      .append(
        Component.literal("Україна")
          .withStyle(ChatFormatting.BLUE)
      )
  }

  fun tick() {
    this.updateGameBar()

    for (team in this.teams)
      team.tick()

    nextPlayer@ for (player in this.server.playerList.players) {
      if (interestPoint.isPlayerOnPoint(player)) {
        //
        // Try to identify player's team
        //

        val playerTeam = player.team ?: continue

        for (team in this.teams) {
          val svoVanillaTeam = team.vanillaTeam ?: continue

          if (svoVanillaTeam == playerTeam) {
            //
            // Give team a victory point
            //

            TheMod.LOGGER.info("Team scores a point")
            ++team.victoryPoints
            continue@nextPlayer
          }
        }
      }
    }
  }
}