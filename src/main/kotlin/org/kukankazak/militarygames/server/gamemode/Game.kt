package org.kukankazak.militarygames.server.gamemode

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.server.bossevents.CustomBossEvent
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.entity.player.Player
import net.minecraft.world.phys.Vec3
import org.joml.Vector3d
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.common.BEING_ON_CONTROL_POINT_REWARD
import org.kukankazak.militarygames.common.BEING_ON_CONTROL_POINT_REWARD_INTERVAL
import org.kukankazak.militarygames.common.PLAYER_KILL_REWARD
import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.common.zones.CombinationZone
import org.kukankazak.militarygames.common.zones.CubicZone
import org.kukankazak.militarygames.common.zones.PolygonZone
import org.kukankazak.militarygames.common.zones.RectangleZone
import org.kukankazak.militarygames.common.zones.VerticalSliceZone
import org.kukankazak.militarygames.common.zones.Zone
import org.kukankazak.militarygames.network.NetworkController
import org.kukankazak.militarygames.server.data.players.PlayerDataController
import kotlin.math.atan2
import kotlin.math.sqrt

//
// This class represent the game and its state
//
class Game {
  private val server: MinecraftServer

  private val teamOffense: TeamState
  private val teamDefense: TeamState

  private val victoryStatusBar: CustomBossEvent

  private var gameIsActive: Boolean = false

  private val gameMapZone: Zone
  private val capturePointZone: Zone
  private val teamOffenseBaseZone: Zone
  private val teamDefenseBaseZone: Zone

  private val teamOffenseSpawnPoint: Vec3
  val teamOffenseVehicleSpawnPoint: Vec3
  val teamOffenseVehicleSpawnYaw: Float
  val teamOffenseVehicleSpawnZone: Zone
  val teamOffenseShopZone: Zone

  private val teamDefenseSpawnPoint: Vec3
  val teamDefenseVehicleSpawnPoint: Vec3
  val teamDefenseVehicleSpawnYaw: Float
  val teamDefenseVehicleSpawnZone: Zone
  val teamDefenseShopZone: Zone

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

    this.gameMapZone = PolygonZone(listOf(
      Vector3d( 365.0, 200.0,  -788.0),
      Vector3d( 811.0, 200.0,  -788.0),
      Vector3d( 811.0, 200.0,  -706.0),
      Vector3d(1172.0, 200.0,  -706.0),
      Vector3d(1172.0, 200.0,  -911.0),
      Vector3d(1264.0, 200.0,  -911.0),
      Vector3d(1264.0, 200.0, -1303.0),
      Vector3d(1355.0, 200.0, -1303.0),
      Vector3d(1355.0, 200.0, -1372.0),
      Vector3d(1385.0, 200.0, -1372.0),
      Vector3d(1385.0, 200.0, -1688.0),
      Vector3d(1289.0, 200.0, -1688.0),
      Vector3d(1289.0, 200.0, -2189.0),
      Vector3d( 394.0, 200.0, -2189.0),
      Vector3d( 394.0, 200.0, -1849.0),
      Vector3d( 344.0, 200.0, -1849.0),
      Vector3d( 344.0, 200.0, -1709.0),
      Vector3d( 271.0, 200.0, -1709.0),
      Vector3d( 271.0, 200.0, -1595.0),
      Vector3d( 322.0, 200.0, -1595.0),
      Vector3d( 322.0, 200.0, -1408.0),
      Vector3d( 365.0, 200.0, -1408.0),
    ))

    this.capturePointZone = CombinationZone(listOf(
      VerticalSliceZone(
        PolygonZone(listOf(
          Vector3d(439.0, 200.0, -1377.0),
          Vector3d(439.0, 200.0, -1297.0),
          Vector3d(463.0, 200.0, -1297.0),
          Vector3d(463.0, 200.0, -1303.0),
          Vector3d(475.0, 200.0, -1303.0),
          Vector3d(475.0, 200.0, -1259.0),
          Vector3d(469.0, 200.0, -1259.0),
          Vector3d(469.0, 200.0, -1235.0),
          Vector3d(605.0, 200.0, -1235.0),
          Vector3d(605.0, 200.0, -1259.0),
          Vector3d(599.0, 200.0, -1259.0),
          Vector3d(599.0, 200.0, -1303.0),
          Vector3d(611.0, 200.0, -1303.0),
          Vector3d(611.0, 200.0, -1297.0),
          Vector3d(635.0, 200.0, -1297.0),
          Vector3d(635.0, 200.0, -1377.0),
          Vector3d(611.0, 200.0, -1377.0),
          Vector3d(611.0, 200.0, -1355.0),
          Vector3d(557.0, 200.0, -1355.0),
          Vector3d(557.0, 200.0, -1378.0),
          Vector3d(517.0, 200.0, -1378.0),
          Vector3d(517.0, 200.0, -1355.0),
          Vector3d(463.0, 200.0, -1355.0),
          Vector3d(463.0, 200.0, -1377.0),
        )),
        82.0, 122.0
      ),
      VerticalSliceZone(
        PolygonZone(listOf(
          Vector3d(1222.0, 300.0, -1391.0),
          Vector3d(1273.0, 300.0, -1371.0),
          Vector3d(1305.0, 300.0, -1409.0),
          Vector3d(1310.0, 300.0, -1418.0),
          Vector3d(1310.0, 300.0, -1423.0),
          Vector3d(1327.0, 300.0, -1453.0),
          Vector3d(1333.0, 300.0, -1463.0),
          Vector3d(1332.0, 300.0, -1468.0),
          Vector3d(1332.0, 300.0, -1485.0),
          Vector3d(1338.0, 300.0, -1500.0),
          Vector3d(1338.0, 300.0, -1536.0),
          Vector3d(1332.0, 300.0, -1551.0),
          Vector3d(1328.0, 300.0, -1566.0),
          Vector3d(1328.0, 300.0, -1582.0),
          Vector3d(1317.0, 300.0, -1618.0),
          Vector3d(1317.0, 300.0, -1625.0),
          Vector3d(1312.0, 300.0, -1639.0),
          Vector3d(1306.0, 300.0, -1639.0),
          Vector3d(1267.0, 300.0, -1655.0),
          Vector3d(1265.0, 300.0, -1655.0),
          Vector3d(1221.0, 300.0, -1633.0),
          Vector3d(1198.0, 300.0, -1648.0),
          Vector3d(1187.0, 300.0, -1652.0),
          Vector3d(1185.0, 300.0, -1652.0),
          Vector3d(1142.0, 300.0, -1653.0),
          Vector3d(1142.0, 300.0, -1670.0),
          Vector3d(1046.0, 300.0, -1670.0),
          Vector3d(1046.0, 300.0, -1734.0),
          Vector3d(1000.0, 300.0, -1734.0),
          Vector3d(1000.0, 300.0, -1670.0),
          Vector3d( 961.0, 300.0, -1670.0),
          Vector3d( 957.0, 300.0, -1765.0),
          Vector3d( 919.0, 300.0, -1765.0),
          Vector3d( 823.0, 300.0, -1768.0),
          Vector3d( 793.0, 300.0, -1768.0),
          Vector3d( 793.0, 300.0, -1752.0),
          Vector3d( 679.0, 300.0, -1752.0),
          Vector3d( 662.0, 300.0, -1752.0),
          Vector3d( 647.0, 300.0, -1752.0),
          Vector3d( 647.0, 300.0, -1753.0),
          Vector3d( 588.0, 300.0, -1753.0),
          Vector3d( 576.0, 300.0, -1752.0),
          Vector3d( 576.0, 300.0, -1755.0),
          Vector3d( 584.0, 300.0, -1756.0),
          Vector3d( 584.0, 300.0, -1792.0),
          Vector3d( 548.0, 300.0, -1792.0),
          Vector3d( 514.0, 300.0, -1792.0),
          Vector3d( 514.0, 300.0, -1713.0),
          Vector3d( 499.0, 300.0, -1714.0),
          Vector3d( 497.0, 300.0, -1716.0),
          Vector3d( 439.0, 300.0, -1730.0),
          Vector3d( 419.0, 300.0, -1735.0),
          Vector3d( 413.0, 300.0, -1735.0),
          Vector3d( 411.0, 300.0, -1733.0),
          Vector3d( 410.0, 300.0, -1680.0),
          Vector3d( 439.0, 300.0, -1675.0),
          Vector3d( 438.0, 300.0, -1635.0),
          Vector3d( 425.0, 300.0, -1635.0),
          Vector3d( 394.0, 300.0, -1635.0),
          Vector3d( 394.0, 300.0, -1590.0),
          Vector3d( 378.0, 300.0, -1590.0),
          Vector3d( 378.0, 300.0, -1572.0),
          Vector3d( 398.0, 300.0, -1572.0),
          Vector3d( 398.0, 300.0, -1504.0),
          Vector3d( 378.0, 300.0, -1504.0),
          Vector3d( 378.0, 300.0, -1486.0),
          Vector3d( 448.0, 300.0, -1486.0),
          Vector3d( 447.0, 300.0, -1376.0),
          Vector3d( 732.0, 300.0, -1373.0),
          Vector3d( 732.0, 300.0, -1186.0),
          Vector3d( 807.0, 300.0, -1186.0),
          Vector3d( 807.0, 300.0, -1373.0),
          Vector3d( 919.0, 300.0, -1385.0),
          Vector3d( 957.0, 300.0, -1385.0),
          Vector3d( 957.0, 300.0, -1388.0),
          Vector3d(1074.0, 300.0, -1389.0),
          Vector3d(1074.0, 300.0, -1369.0),
          Vector3d(1123.0, 300.0, -1370.0),
          Vector3d(1159.0, 300.0, -1370.0),
          Vector3d(1159.0, 300.0, -1374.0),
          Vector3d(1204.0, 300.0, -1374.0)
        )),
        38.0, 228.0
      ),
      CubicZone(
        947.0, 6.0, -1559.0,
        1181.0, 39.0, -1476.0
      ),
      CubicZone(
        1116.0, 6.0, -1568.0,
        1136.0, 39.0, -1468.0
      )
    ))

    this.teamOffenseBaseZone = RectangleZone(200.0, -1080.0, 1400.0, -450.0)
    this.teamDefenseBaseZone = RectangleZone(900.0, -2350.0, 1400.0, -1900.0)

    this.teamOffenseSpawnPoint = Vec3(426.5, 40.0, -922.5)
    this.teamOffenseVehicleSpawnPoint = Vec3(449.5, 41.0, -900.5)
    this.teamOffenseVehicleSpawnYaw = -90.0f
    this.teamOffenseVehicleSpawnZone = CubicZone(
      441.0, 48.0, -905.0,
      458.0, 60.0, -896.0
    )
    this.teamOffenseShopZone = CubicZone(
      409.0, 39.0, -963.0,
      472.0, 49.0, -894.0
    )

    this.teamDefenseSpawnPoint = Vec3(1251.5, 49.0, -2021.5)
    this.teamDefenseVehicleSpawnPoint = Vec3(1246.5, 50.0, -2007.5)
    this.teamDefenseVehicleSpawnYaw = 90.0f
    this.teamDefenseVehicleSpawnZone = CubicZone(
      1255.0, 39.0, -2012.0,
      1238.0, 51.0, -2003.0
    )
    this.teamDefenseShopZone = CubicZone(
      1203.0, 48.0, -2041.0,
      1259.0, 58.0, -2002.0
    )
  }

  fun getServer(): MinecraftServer {
    return this.server
  }

  fun startGame() {
    this.gameIsActive = true
  }

  fun getTeamBySide(teamSide: TeamSide): TeamState {
    return when(teamSide) {
      TeamSide.OFFENSE -> this.teamOffense
      TeamSide.DEFENSE -> this.teamDefense
    }
  }

  fun giveVictoryPoints(receiverTeam: TeamSide, points: Int) {
    this.giveVictoryPoints(this.getTeamBySide(receiverTeam), points)
  }

  fun giveVictoryPoints(receiver: TeamState, points: Int) {
    val sender = this.getTeamBySide(receiver.teamSide.getOpposite())
    receiver.victoryPoints += points
    sender.victoryPoints -= points
  }

  fun getPlayersTeam(player: Player): TeamState? {
    val vanillaTeam = this.server.scoreboard.getPlayersTeam(player.scoreboardName)

    if (vanillaTeam == this.teamOffense.getVanillaTeam())
      return this.teamOffense
    if (vanillaTeam == this.teamDefense.getVanillaTeam())
      return this.teamDefense

    return null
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

    for (player in this.server.playerList.players) {
      val playerVars = PlayerDataController.getPlayerVars(player)

      if (playerVars.isInsideCapturePoint) {
        if (playerVars.ticksUntilNextCaptureReward <= 0) {
          playerVars.ticksUntilNextCaptureReward = BEING_ON_CONTROL_POINT_REWARD_INTERVAL

          val playersTeam = this.getPlayersTeam(player)
          if (playersTeam != null) {
            this.giveVictoryPoints(playersTeam, BEING_ON_CONTROL_POINT_REWARD)
          }
        }
        else {
          --playerVars.ticksUntilNextCaptureReward
        }
      }

      val playerSyncData = PlayerDataController.getPlayerSyncData(player)
      playerSyncData.isInsideCapturePoint = playerVars.isInsideCapturePoint
    }

    this.teamOffense.tick(this.gameIsActive)
    this.teamDefense.tick(this.gameIsActive)

    this.doNetworkSync()
  }

  private fun doNetworkSync() {
    PlayerDataController.getAllDirtySyncDataEntries().forEach { syncData ->
      val player = this.server.playerList.getPlayer(syncData.playerUUID) ?: return
      NetworkController.sendPacketToPlayer(player, syncData.toSyncPacket())
      syncData.isDirty = false
    }

    for (team in listOf(this.teamOffense, this.teamDefense)) {
      val syncData = team.syncData

      if (syncData.isDirty) {
        val syncPacket = syncData.toSyncPacket()

        for (player in this.server.playerList.players) {
          if (team.isPlayerInTeam(player)) {
            NetworkController.sendPacketToPlayer(player, syncPacket)
          }
        }

        syncData.isDirty = false
      }
    }
  }

  private fun checkPlayerForMapBounds(player: ServerPlayer) {
    val playerPosition = player.position()
    val vehicle = player.vehicle

    if (vehicle != null) {
      //
      // Player is inside a vehicle.
      // Apply a bounce instead of teleporting.
      //

      val position = vehicle.position()

      if (this.gameMapZone.isPointInZone(position.x, position.y, position.z)) {
        return
      }

      val destination = this.gameMapZone.findClosestPointInside(
        position.x,
        position.y,
        position.z,
        3.0
      )

      // Calculate the inward direction from the border.
      val inwardX = destination.x - position.x
      val inwardZ = destination.z - position.z

      val inwardLengthSquared = inwardX * inwardX + inwardZ * inwardZ

      // Normalize the inward direction.
      val inverseLength = 1.0 / sqrt(inwardLengthSquared)
      val normalX = inwardX * inverseLength
      val normalZ = inwardZ * inverseLength

      // Check whether the vehicle is actually moving out of the zone.
      val velocity = vehicle.deltaMovement
      val velocityTowardsInterior = velocity.x * normalX + velocity.z * normalZ

      // Prevent repeatedly reversing the velocity while the vehicle
      // is still outside the boundary or when multiple passengers
      // trigger this callback during the same tick.
      if (velocityTowardsInterior >= 0.0) {
        return
      }

      //
      // Rotate the vehicle to face the interior.
      //

      // Minecraft yaw: 0 = south (+Z), 90 = west (-X).
      val yaw = Math.toDegrees(atan2(-normalX, normalZ)).toFloat()

      vehicle.setYRot(yaw)
      vehicle.yRotO = yaw

      //
      // Reverse the entire velocity vector.
      // Its magnitude remains unchanged.
      //

      vehicle.deltaMovement = velocity.scale(-5.0)

      // Make sure the velocity update is synchronized with clients.
      vehicle.hurtMarked = true

      return
    }

    //
    // Player is on foot.
    //

    if (!this.gameMapZone.isPointInZone(playerPosition.x, playerPosition.y, playerPosition.z)) {
      val destination = this.gameMapZone.findClosestPointInside(
        playerPosition.x,
        playerPosition.y,
        playerPosition.z,
        0.5
      )

      player.teleportTo(
        destination.x,
        destination.y,
        destination.z
      )

      player.deltaMovement = Vec3.ZERO
    }
  }

  private fun checkPlayerForOppositeTeamBaseBounds(player: ServerPlayer, baseZone: Zone) {
    val playerPosition = player.position()
    val vehicle = player.vehicle

    if (vehicle != null) {
      //
      // Player is inside a vehicle.
      // Apply a bounce instead of teleporting.
      //

      val position = vehicle.position()

      if (!baseZone.isPointInZone(position.x, position.y, position.z)) {
        return
      }

      val destination = baseZone.findClosestPointOutside(
        position.x,
        position.y,
        position.z,
        3.0
      )

      // Calculate the inward direction from the border.
      val inwardX = destination.x - position.x
      val inwardZ = destination.z - position.z

      val inwardLengthSquared = inwardX * inwardX + inwardZ * inwardZ

      // Normalize the inward direction.
      val inverseLength = 1.0 / sqrt(inwardLengthSquared)
      val normalX = inwardX * inverseLength
      val normalZ = inwardZ * inverseLength

      // Check whether the vehicle is actually moving out of the zone.
      val velocity = vehicle.deltaMovement
      val velocityTowardsOutside = velocity.x * normalX + velocity.z * normalZ

      // Prevent repeatedly reversing the velocity while the vehicle
      // is still outside the boundary or when multiple passengers
      // trigger this callback during the same tick.
      if (velocityTowardsOutside >= 0.0) {
        return
      }

      //
      // Rotate the vehicle to face the interior.
      //

      // Minecraft yaw: 0 = south (+Z), 90 = west (-X).
      val yaw = Math.toDegrees(atan2(-normalX, normalZ)).toFloat()

      vehicle.yRot = yaw
      vehicle.yRotO = yaw

      //
      // Reverse the entire velocity vector.
      // Its magnitude remains unchanged.
      //

      vehicle.deltaMovement = velocity.scale(-5.0)

      // Make sure the velocity update is synchronized with clients.
      vehicle.hurtMarked = true

      return
    }

    //
    // Player is on foot.
    //

    if (baseZone.isPointInZone(playerPosition.x, playerPosition.y, playerPosition.z)) {
      val destination = baseZone.findClosestPointOutside(
        playerPosition.x,
        playerPosition.y,
        playerPosition.z,
        0.5
      )

      player.teleportTo(
        destination.x,
        destination.y,
        destination.z
      )

      player.deltaMovement = Vec3.ZERO
    }
  }

  //
  // Called each tick when player's position changes
  //
  fun onPlayerMoved(player: ServerPlayer, previousPosition: Vec3, currentPosition: Vec3) {
    if (!this.gameIsActive)
      return

    this.checkPlayerForMapBounds(player)

    val playerData = PlayerDataController.getPlayerVars(player)

    playerData.isInsideCapturePoint = this.capturePointZone.isPointInZone(currentPosition.x, currentPosition.y, currentPosition.z)

    if (this.teamOffense.isPlayerInTeam(player)) {
      this.checkPlayerForOppositeTeamBaseBounds(player, this.teamDefenseBaseZone)
    }
    else if (this.teamDefense.isPlayerInTeam(player)) {
      this.checkPlayerForOppositeTeamBaseBounds(player, this.teamOffenseBaseZone)
    }
  }

  fun processPlayerDeath(player: ServerPlayer) {
    //
    // FIXME: We're giving points for any player death, not only for kills by the opposite team. Is this right?
    //

    if (this.teamOffense.isPlayerInTeam(player)) {
      this.giveVictoryPoints(this.teamDefense, PLAYER_KILL_REWARD)
    }
    else if (this.teamDefense.isPlayerInTeam(player)) {
      this.giveVictoryPoints(this.teamOffense, PLAYER_KILL_REWARD)
    }
  }

  fun syncTeamDataWithPlayer(player: ServerPlayer) {
    val team = this.getPlayersTeam(player) ?: return
    val syncData = team.syncData
    NetworkController.sendPacketToPlayer(player, syncData.toSyncPacket())
  }

  fun initialDataSyncWithPlayer(player: ServerPlayer) {
    val syncData = PlayerDataController.getPlayerSyncData(player)
    NetworkController.sendPacketToPlayer(player, syncData.toSyncPacket())
    this.syncTeamDataWithPlayer(player)
  }
}