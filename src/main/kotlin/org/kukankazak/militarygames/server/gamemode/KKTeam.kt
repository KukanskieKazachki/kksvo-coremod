@file:OptIn(ExperimentalUnsignedTypes::class)

package org.kukankazak.militarygames.server.gamemode

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.scores.PlayerTeam
import org.joml.Vector3d
import org.kukankazak.militarygames.common.*
import org.kukankazak.militarygames.common.zones.Zone
import org.kukankazak.militarygames.server.data.teams.ServerTeamSyncData

class KKTeam(
  private val server: MinecraftServer,

  // What team is it
  val teamSide: TeamSide,

  // Human name of the team
  val displayName: String,

  // Color of the team
  val color: ChatFormatting,

  // Zone that other teams cannot enter
  val exclusiveZone: Zone,

  // Spawn position and rotation
  val spawnPos: Vector3d,
  val spawnYaw: Float,

  // Zone in which shop is available
  val shopZone: Zone,

  // Spawn position and rotation for vehicles bought in the shop
  val vehiclesSpawnPos: Vector3d,
  val vehiclesSpawnYaw: Float,

  // Zone that must be empty for bought vehicles to spawn
  val vehiclesSpawnZone: Zone,

  // Frequency to set on radio transceivers
  val radioFrequency: String,

  // Packed image to use for a team dog tag. Image is 16x16 pixels. Each pixel encoded by 4 bits.
  // Each byte encodes 2 pixels. Pixels are arranged by COLUMNS, not ROWS (i.e. first 8 bytes
  // represent the first COLUMN, not the first ROW). In each column pixels are placed from top to
  // bottom. Total array size must be exactly 128.
  val dogTagImage: UByteArray,

  val helmetItemId: ResourceLocation,
  val armorItemId: ResourceLocation
) {
  var money: Double = INITIAL_TEAM_BUDGET
  var income: Double = INITIAL_TEAM_INCOME

  var victoryPoints: Int = 0
  var incomeStep: Int = -1

  val syncData: ServerTeamSyncData = ServerTeamSyncData(this.teamSide)

  private var ticksBeforeNextPayout: Int = TEAM_INCOME_INTERVAL

  fun getId(): String {
    return this.teamSide.teamId
  }

  fun initializeVanillaTeam() {
    val scoreboard = this.server.scoreboard

    val team = scoreboard.addPlayerTeam(this.teamSide.teamId)
    team.displayName = Component.literal(this.displayName).withStyle(this.color)
  }

  fun getVanillaTeam(): PlayerTeam {
    val scoreboard = this.server.scoreboard
    val playerTeam = scoreboard.getPlayerTeam(this.getId())
    return playerTeam ?: throw IllegalStateException("Team was deleted by some op?")
  }

  fun getPlayers(): Collection<ServerPlayer> {
    val vanillaTeam = this.getVanillaTeam()

    val result = ArrayList<ServerPlayer>()
    for (playerName in vanillaTeam.players) {
      val player = this.server.playerList.getPlayerByName(playerName) ?: continue
      result.add(player)
    }

    return result
  }

  fun isPlayerInTeam(player: ServerPlayer): Boolean {
    val scoreboard = this.server.scoreboard
    val playersTeam = scoreboard.getPlayersTeam(player.scoreboardName)
    return playersTeam == this.getVanillaTeam()
  }

  fun tick(gameActive: Boolean) {
    if (gameActive) {
      if (this.ticksBeforeNextPayout <= 0) {
        this.money += this.income
        this.ticksBeforeNextPayout = TEAM_INCOME_INTERVAL
      }
      else {
        --this.ticksBeforeNextPayout
      }
    }

    this.syncData.balance = this.money
  }
}
