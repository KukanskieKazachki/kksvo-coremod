package org.kukankazak.militarygames.server.gamemode

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.server.bossevents.CustomBossEvent
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.common.TeamSide

//
// This class represent the game and its state
//
class Game {
  private val server: MinecraftServer

  private val teamOffense: TeamState
  private val teamDefense: TeamState

  private val victoryStatusBar: CustomBossEvent

  constructor(server: MinecraftServer) {
    this.server = server

    this.teamOffense = TeamState(this.server, TeamSide.OFFENSE, "Россия", ChatFormatting.DARK_GREEN)
    this.teamDefense = TeamState(this.server, TeamSide.DEFENSE, "Україна", ChatFormatting.BLUE)

    this.victoryStatusBar = this.server.customBossEvents.create(
      ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "victory_status"),
      Component.empty()
    )

    this.teamOffense.initializeVanillaTeam()
    this.teamDefense.initializeVanillaTeam()
  }

  fun getTeamBySide(teamSide: TeamSide): TeamState {
    return when(teamSide) {
      TeamSide.OFFENSE -> this.teamOffense
      TeamSide.DEFENSE -> this.teamDefense
    }
  }

  fun giveVictoryPoints(receiverTeam: TeamSide, points: Int) {
    val receiver = this.getTeamBySide(receiverTeam)
    val sender = this.getTeamBySide(receiverTeam.getOpposite())

    receiver.victoryPoints += points
    sender.victoryPoints -= points
  }

  fun updateVictoryStatusBar() {
    this.victoryStatusBar.name = Component.empty()
      .withStyle(ChatFormatting.BOLD)
      .append(
        Component.literal(this.teamOffense.displayName)
          .withStyle(this.teamOffense.color)
      )
      .append("   ")
      .append(
        Component.literal(this.teamOffense.victoryPoints.toString())
          .withStyle(this.teamOffense.color)
      )
      .append(
        Component.literal(" - ")
          .withStyle(ChatFormatting.WHITE)
      )
      .append(
        Component.literal(this.teamDefense.victoryPoints.toString())
          .withStyle(this.teamDefense.color)
      )
      .append("   ")
      .append(
        Component.literal(this.teamDefense.displayName)
          .withStyle(this.teamDefense.color)
      )

    this.victoryStatusBar.max = this.teamOffense.victoryPoints + this.teamDefense.victoryPoints
    this.victoryStatusBar.value = this.teamOffense.victoryPoints

    for (player in this.server.playerList.players)
      this.victoryStatusBar.addPlayer(player)
  }

  fun tick() {
    //
    // FIXME: Don't update this shit each fucking tick
    //
    this.updateVictoryStatusBar()
  }
}