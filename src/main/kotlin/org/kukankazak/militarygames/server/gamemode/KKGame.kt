@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalTime::class)

package org.kukankazak.militarygames.server.gamemode

import net.minecraft.ChatFormatting
import net.minecraft.core.BlockPos
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.IntArrayTag
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.server.bossevents.CustomBossEvent
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.damagesource.DamageSource
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.GameRules
import net.minecraft.world.level.GameType
import net.minecraft.world.phys.Vec3
import net.minecraftforge.registries.ForgeRegistries
import org.joml.Vector3d
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.common.BEING_ON_CONTROL_POINT_REWARD
import org.kukankazak.militarygames.common.BEING_ON_CONTROL_POINT_REWARD_INTERVAL
import org.kukankazak.militarygames.common.FORCE_NETWORK_SYNC_INTERVAL
import org.kukankazak.militarygames.common.INITIAL_TEAM_BUDGET
import org.kukankazak.militarygames.common.INITIAL_TEAM_INCOME
import org.kukankazak.militarygames.common.PLAYER_KILL_REWARD
import org.kukankazak.militarygames.common.PREPARATION_TIME
import org.kukankazak.militarygames.common.TEAM_INCOME_STAGES
import org.kukankazak.militarygames.common.TOTAL_VICTORY_POINTS
import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.common.inventory.InventoryLocks
import org.kukankazak.militarygames.common.sounds.ModSounds
import org.kukankazak.militarygames.common.translation.chooseRandomTranslationKey
import org.kukankazak.militarygames.common.zones.*
import org.kukankazak.militarygames.network.NetworkController
import org.kukankazak.militarygames.server.data.game.ServerGameSyncData
import org.kukankazak.militarygames.server.data.players.PlayerDataController
import top.theillusivec4.curios.api.CuriosApi
import kotlin.math.atan2
import kotlin.math.floor
import kotlin.math.sqrt
import kotlin.time.Clock
import kotlin.time.Duration.Companion.seconds
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

//
// This class represent the game and its state
//
class KKGame {
  companion object {
    private const val DELETE_ON_DEATH_TAG = "militarygames_delete_on_death"
    private const val IGNORE_ON_DEATH_TAG = "militarygames_ignore_on_death"
  }

  private val server: MinecraftServer

  private val teams: List<KKTeam>

  private val mapZone: Zone
  private val spectatorsSpawnPos: Vector3d
  private val spectatorsSpawnYaw: Float
  private val capturePointZone: Zone

  private var gameIsActive: Boolean = false
  private val victoryStatusBar: CustomBossEvent

  private var ticksBeforeNextForceSync: Int = FORCE_NETWORK_SYNC_INTERVAL

  private val syncData: ServerGameSyncData = ServerGameSyncData()

  private var preparationEndsAt: Instant
    set(value) { syncData.preparationEndAt = value }
    get() = syncData.preparationEndAt

  private val preparationActive: Boolean
    get() = Clock.System.now() < this.preparationEndsAt

  constructor(server: MinecraftServer) {
    this.server = server

    this.teams = listOf(
      KKTeam(
        server            = this.server,
        teamSide          = TeamSide.OFFENSE,
        displayName       = "Россия",
        color             = ChatFormatting.DARK_GREEN,
        exclusiveZone     = RectangleZone(200.0, -1080.0,
                                          710.0, -450.0),
        spawnPos          = Vector3d(426.5, 40.0, -922.5),
        spawnYaw          = -90.0f,
        shopZone          = CubicZone(409.0, 39.0, -963.0,
                                      472.0, 49.0, -894.0),
        vehiclesSpawnPos  = Vector3d(449.5, 41.0, -900.5),
        vehiclesSpawnYaw  = -90.0f,
        vehiclesSpawnZone = CubicZone(441.0, 48.0, -905.0,
                                      458.0, 60.0, -896.0),
        radioFrequency    = "462.55",
        dogTagImage       = ubyteArrayOf(
          0x11u, 0x11u, 0x81u, 0x88u, 0x88u, 0x38u, 0x33u, 0x33u,
          0x11u, 0x11u, 0x81u, 0x88u, 0x88u, 0x38u, 0x33u, 0x33u,
          0x01u, 0x11u, 0x81u, 0x88u, 0x88u, 0x38u, 0x03u, 0x30u,
          0x01u, 0x11u, 0x81u, 0x88u, 0x88u, 0x38u, 0x30u, 0x30u,
          0x01u, 0x11u, 0x81u, 0x88u, 0x88u, 0x08u, 0x33u, 0x30u,
          0x01u, 0x11u, 0x81u, 0x88u, 0x88u, 0x30u, 0x33u, 0x30u,
          0x01u, 0x11u, 0x81u, 0x88u, 0x08u, 0x38u, 0x33u, 0x30u,
          0x01u, 0x11u, 0x81u, 0x88u, 0x80u, 0x38u, 0x33u, 0x30u,
          0x01u, 0x11u, 0x81u, 0x08u, 0x88u, 0x38u, 0x33u, 0x30u,
          0x01u, 0x11u, 0x81u, 0x80u, 0x88u, 0x38u, 0x33u, 0x30u,
          0x01u, 0x11u, 0x01u, 0x88u, 0x88u, 0x38u, 0x33u, 0x30u,
          0x01u, 0x11u, 0x80u, 0x88u, 0x88u, 0x38u, 0x33u, 0x30u,
          0x01u, 0x01u, 0x81u, 0x88u, 0x88u, 0x38u, 0x33u, 0x30u,
          0x01u, 0x10u, 0x81u, 0x88u, 0x88u, 0x38u, 0x33u, 0x30u,
          0x11u, 0x11u, 0x81u, 0x88u, 0x88u, 0x38u, 0x33u, 0x33u,
          0x11u, 0x11u, 0x81u, 0x88u, 0x88u, 0x38u, 0x33u, 0x33u
        ),
        helmetItemId      = ResourceLocation.fromNamespaceAndPath("superbwarfare", "ru_helmet_6b47"),
        armorItemId       = ResourceLocation.fromNamespaceAndPath("superbwarfare", "ru_chest_6b43")
      ),
      KKTeam(
        server            = this.server,
        teamSide          = TeamSide.DEFENSE,
        displayName       = "Україна",
        color             = ChatFormatting.BLUE,
        exclusiveZone     = RectangleZone(900.0, -2350.0,
                                          1400.0, -1900.0),
        spawnPos          = Vector3d(1251.5, 49.0, -2021.5),
        spawnYaw          = 90.0f,
        shopZone          = CubicZone(1203.0, 48.0, -2041.0,
                                      1259.0, 58.0, -2002.0),
        vehiclesSpawnPos  = Vector3d(1246.5, 50.0, -2007.5),
        vehiclesSpawnYaw  = 90.0f,
        vehiclesSpawnZone = CubicZone(1255.0, 39.0, -2012.0,
                                      1238.0, 51.0, -2003.0),
        radioFrequency    = "014.88",
        dogTagImage       = ubyteArrayOf(
          0x88u, 0x88u, 0x88u, 0x88u, 0x55u, 0x55u, 0x55u, 0x55u,
          0x88u, 0x88u, 0x88u, 0x88u, 0x55u, 0x55u, 0x55u, 0x55u,
          0x88u, 0x88u, 0x88u, 0x88u, 0x55u, 0x55u, 0x55u, 0x55u,
          0x88u, 0x88u, 0x88u, 0x88u, 0x55u, 0x55u, 0x55u, 0x55u,
          0x88u, 0x77u, 0x77u, 0x77u, 0x77u, 0x77u, 0x57u, 0x55u,
          0x88u, 0x57u, 0x55u, 0x55u, 0x55u, 0x55u, 0x77u, 0x55u,
          0x88u, 0x77u, 0x77u, 0x77u, 0x77u, 0x57u, 0x77u, 0x55u,
          0x88u, 0x57u, 0x55u, 0x55u, 0x55u, 0x55u, 0x75u, 0x55u,
          0x88u, 0x57u, 0x55u, 0x55u, 0x55u, 0x55u, 0x75u, 0x55u,
          0x88u, 0x77u, 0x77u, 0x77u, 0x77u, 0x57u, 0x77u, 0x55u,
          0x88u, 0x57u, 0x55u, 0x55u, 0x55u, 0x55u, 0x77u, 0x55u,
          0x88u, 0x77u, 0x77u, 0x77u, 0x77u, 0x77u, 0x57u, 0x55u,
          0x88u, 0x88u, 0x88u, 0x88u, 0x55u, 0x55u, 0x55u, 0x55u,
          0x88u, 0x88u, 0x88u, 0x88u, 0x55u, 0x55u, 0x55u, 0x55u,
          0x88u, 0x88u, 0x88u, 0x88u, 0x55u, 0x55u, 0x55u, 0x55u,
          0x88u, 0x88u, 0x88u, 0x88u, 0x55u, 0x55u, 0x55u, 0x55u
        ),
        helmetItemId      = ResourceLocation.fromNamespaceAndPath("superbwarfare", "us_helmet_pasgt"),
        armorItemId       = ResourceLocation.fromNamespaceAndPath("superbwarfare", "us_chest_iotv")
      )
    )

    // Check that each team has a unique side and there's a team for each side
    assert(this.teams.distinctBy { it.teamSide }.size == this.teams.size)
    assert(this.teams.size == TeamSide.entries.size)

    this.mapZone = PolygonZone(listOf(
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

    this.spectatorsSpawnPos = Vector3d(937.5, 170.0, -1517.5)
    this.spectatorsSpawnYaw = -90.0f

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

    this.victoryStatusBar = this.server.customBossEvents.create(
      ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "victory_status"),
      Component.empty()
    )
    this.updateVictoryStatus()

    this.teams.forEach { team -> team.initializeVanillaTeam() }
  }

  fun getServer(): MinecraftServer {
    return this.server
  }

  fun startGame() {
    this.teams.forEach { team ->
      team.money = INITIAL_TEAM_BUDGET
      team.income = INITIAL_TEAM_INCOME
      team.victoryPoints = TOTAL_VICTORY_POINTS / this.teams.size
      team.incomeStep = -1
    }

    this.updateVictoryStatus()

    for (player in this.server.playerList.players) {
      val playersTeam = this.getPlayersTeam(player)

      if (playersTeam == null) {
        player.setGameMode(GameType.SPECTATOR)
        player.teleportTo(
          player.serverLevel(),
          this.spectatorsSpawnPos.x, this.spectatorsSpawnPos.y, this.spectatorsSpawnPos.z,
          this.spectatorsSpawnYaw, 0.0f)
        player.deltaMovement = Vec3.ZERO
      }
      else {
        player.setGameMode(GameType.SURVIVAL)
        player.health = player.maxHealth
        player.foodData.foodLevel = 20
        player.foodData.setExhaustion(0.0f)
        player.foodData.setSaturation(20.0f)
        player.inventory.clearContent()
        player.teleportTo(
          player.serverLevel(),
          playersTeam.spawnPos.x, playersTeam.spawnPos.y, playersTeam.spawnPos.z,
          playersTeam.spawnYaw, 0.0f)
        player.deltaMovement = Vec3.ZERO

        player.setRespawnPosition(
          this.server.overworld().dimension(),
          BlockPos(
            floor(playersTeam.spawnPos.x).toInt(),
            floor(playersTeam.spawnPos.y).toInt(),
            floor(playersTeam.spawnPos.z).toInt()
          ),
          playersTeam.spawnYaw,
          true, false
        )

        this.setupPlayersInventory(player)
        this.playPlayerSpawnSound(player)
      }
    }

    val newGameRules = mapOf<GameRules.Key<*>, Any>(
      GameRules.RULE_DOFIRETICK                       to true,  // doFireTick
      GameRules.RULE_MOBGRIEFING                      to true,  // mobGriefing
      GameRules.RULE_KEEPINVENTORY                    to false, // keepInventory
      GameRules.RULE_DOMOBSPAWNING                    to false, // doMobSpawning
      GameRules.RULE_DOMOBLOOT                        to true,  // doMobLoot
      GameRules.RULE_DOBLOCKDROPS                     to true,  // doTileDrops
      GameRules.RULE_DOENTITYDROPS                    to true,  // doEntityDrops
      GameRules.RULE_NATURAL_REGENERATION             to false, // naturalRegeneration
      GameRules.RULE_DAYLIGHT                         to false, // doDaylightCycle
      GameRules.RULE_LOGADMINCOMMANDS                 to false, // logAdminCommands
      GameRules.RULE_SHOWDEATHMESSAGES                to false, // showDeathMessages
      GameRules.RULE_RANDOMTICKING                    to 3,     // randomTickSpeed
      GameRules.RULE_SENDCOMMANDFEEDBACK              to true,  // sendCommandFeedback
      GameRules.RULE_REDUCEDDEBUGINFO                 to false, // reducedDebugInfo
      GameRules.RULE_SPECTATORSGENERATECHUNKS         to true,  // spectatorsGenerateChunks
      GameRules.RULE_SPAWN_RADIUS                     to 0,     // spawnRadius
      GameRules.RULE_DISABLE_ELYTRA_MOVEMENT_CHECK    to false, // disableElytraMovementCheck
      GameRules.RULE_MAX_ENTITY_CRAMMING              to 24,    // maxEntityCramming
      GameRules.RULE_WEATHER_CYCLE                    to false, // doWeatherCycle
      GameRules.RULE_LIMITED_CRAFTING                 to false, // doLimitedCrafting
      GameRules.RULE_ANNOUNCE_ADVANCEMENTS            to false, // announceAdvancements
      GameRules.RULE_DISABLE_RAIDS                    to true,  // disableRaids
      GameRules.RULE_DOINSOMNIA                       to false, // doInsomnia
      GameRules.RULE_DO_IMMEDIATE_RESPAWN             to true,  // doImmediateRespawn
      GameRules.RULE_DROWNING_DAMAGE                  to true,  // drowningDamage
      GameRules.RULE_FALL_DAMAGE                      to true,  // fallDamage
      GameRules.RULE_FIRE_DAMAGE                      to true,  // fireDamage
      GameRules.RULE_FREEZE_DAMAGE                    to true,  // freezeDamage
      GameRules.RULE_DO_PATROL_SPAWNING               to false, // doPatrolSpawning
      GameRules.RULE_DO_TRADER_SPAWNING               to false, // doTraderSpawning
      GameRules.RULE_DO_WARDEN_SPAWNING               to false, // doWardenSpawning
      GameRules.RULE_FORGIVE_DEAD_PLAYERS             to true,  // forgiveDeadPlayers
      GameRules.RULE_UNIVERSAL_ANGER                  to false, // universalAnger
      GameRules.RULE_PLAYERS_SLEEPING_PERCENTAGE      to 101,   // playersSleepingPercentage
      GameRules.RULE_BLOCK_EXPLOSION_DROP_DECAY       to true,  // blockExplosionDropDecay
      GameRules.RULE_MOB_EXPLOSION_DROP_DECAY         to true,  // mobExplosionDropDecay
      GameRules.RULE_TNT_EXPLOSION_DROP_DECAY         to false, // tntExplosionDropDecay
      GameRules.RULE_SNOW_ACCUMULATION_HEIGHT         to 1,     // snowAccumulationHeight
      GameRules.RULE_WATER_SOURCE_CONVERSION          to true,  // waterSourceConversion
      GameRules.RULE_LAVA_SOURCE_CONVERSION           to false, // lavaSourceConversion
      GameRules.RULE_GLOBAL_SOUND_EVENTS              to true,  // globalSoundEvents
      GameRules.RULE_DO_VINES_SPREAD                  to true,  // doVinesSpread
    )

    val serverGameRules = this.server.gameRules
    newGameRules.forEach {
      val rule = serverGameRules.getRule(it.key)
      val value = it.value

      when (rule) {
        is GameRules.BooleanValue -> {
          require(value is Boolean)
          rule.set(value, this.server)
        }

        is GameRules.IntegerValue -> {
          require(value is Int)
          rule.set(value, this.server)
        }
      }
    }

    val overworld = this.server.overworld()
    overworld.dayTime = 13750
    overworld.setWeatherParameters(0, Int.MAX_VALUE, false, false)

    this.doNetworkSync(force = true)

    this.gameIsActive = true
    this.preparationEndsAt = Clock.System.now() + PREPARATION_TIME.seconds
  }

  private fun wipePlayersInventory(player: ServerPlayer) {
    player.inventory.clearContent()

    CuriosApi.getCuriosInventory(player).ifPresent { curios ->
      curios.saveInventory(true)
    }

    player.persistentData.put(InventoryLocks.FIXED_DATA, CompoundTag())
    player.inventoryMenu.broadcastChanges()

    if (player.containerMenu !== player.inventoryMenu) {
      player.containerMenu.broadcastChanges()
    }
  }

  private fun setupPlayersInventory(player: ServerPlayer) {
    val playersTeam = this.getPlayersTeam(player) ?: return

    this.wipePlayersInventory(player)

    val armorStack = ItemStack(ForgeRegistries.ITEMS.getValue(playersTeam.armorItemId)!!, 1)
    armorStack.tag = CompoundTag().apply {
      putBoolean(IGNORE_ON_DEATH_TAG, true)
    }
    InventoryLocks.lockInventorySlot(player, 36+2, armorStack)

    val helmetStack = ItemStack(ForgeRegistries.ITEMS.getValue(playersTeam.helmetItemId)!!, 1)
    helmetStack.tag = CompoundTag().apply {
      putBoolean(IGNORE_ON_DEATH_TAG, true)
    }
    InventoryLocks.lockInventorySlot(player, 36+3, helmetStack)

    val transceiverStack = ItemStack(ForgeRegistries.ITEMS.getValue(
      ResourceLocation.fromNamespaceAndPath("simpleradio", "transceiver"))!!, 1)
    transceiverStack.tag = CompoundTag().apply {
      putString("modulation", "AM")
      putString("frequency", playersTeam.radioFrequency)
    }

    InventoryLocks.lockCuriosSlot(
      player,
      "body", 0,
      transceiverStack
    )

    val dogTagStack = ItemStack(ForgeRegistries.ITEMS.getValue(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "dog_tag"))!!, 1)

    dogTagStack.tag = CompoundTag().apply {
      put("Colors", CompoundTag().apply {
        for (col in 0..15) {
          val columnPixels = IntArray(16)

          for (row in 0..15) {
            val pixelIndex = (col*16)+row
            val byteIndex = pixelIndex.floorDiv(2)
            val indexInByte = pixelIndex.mod(2)

            val byte = playersTeam.dogTagImage[byteIndex]
            val color = (byte.rotateRight(indexInByte*4)) and 0x0Fu

            columnPixels[row] = color.toInt()
          }

          put("Color$col", IntArrayTag(columnPixels))
        }
      })

      put("display", CompoundTag().apply {
        putString("Name", "{\"translate\":\"militarygames.dog_tag_label\",\"with\":[\"%s\"],\"italic\":false}".format(player.scoreboardName))
      })
    }

    InventoryLocks.lockCuriosSlot(
      player,
      "dog_tag", 0,
      dogTagStack
    )

    val crowbarStack = ItemStack(ForgeRegistries.ITEMS.getValue(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "crowbar"))!!, 1)
    crowbarStack.tag = CompoundTag().apply {
      putBoolean(DELETE_ON_DEATH_TAG, true)
    }
    InventoryLocks.giveInventoryBound(player, crowbarStack)

    val militaryShovelStack = ItemStack(ForgeRegistries.ITEMS.getValue(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "military_shovel"))!!, 1)
    militaryShovelStack.tag = CompoundTag().apply {
      putBoolean(DELETE_ON_DEATH_TAG, true)
    }
    InventoryLocks.giveInventoryBound(player, militaryShovelStack)

    val artilleryIndicatorStack = ItemStack(ForgeRegistries.ITEMS.getValue(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "artillery_indicator"))!!, 1)
    artilleryIndicatorStack.tag = CompoundTag().apply {
      putBoolean(DELETE_ON_DEATH_TAG, true)
    }
    InventoryLocks.giveInventoryBound(player, artilleryIndicatorStack)
  }

  fun getTeamBySide(teamSide: TeamSide): KKTeam {
    return this.teams.find { it.teamSide == teamSide }!!
  }

  fun giveVictoryPoints(target: KKTeam, points: Int) {
    val sender = this.getTeamBySide(target.teamSide.getOpposite())
    target.victoryPoints += points
    sender.victoryPoints -= points
    this.updateVictoryStatus()
  }

  fun takeVictoryPoints(target: KKTeam, points: Int) {
    val receiver = this.getTeamBySide(target.teamSide.getOpposite())
    receiver.victoryPoints += points
    target.victoryPoints -= points
    this.updateVictoryStatus()
  }

  fun getPlayersTeam(player: Player): KKTeam? {
    val playersVanillaTeam = this.server.scoreboard.getPlayersTeam(player.scoreboardName)
    return this.teams.find { it.getVanillaTeam() == playersVanillaTeam }
  }

  fun updateVictoryStatus() {
    assert(this.teams.size == 2)

    val teamOffense = this.getTeamBySide(TeamSide.OFFENSE)
    val teamDefense = this.getTeamBySide(TeamSide.DEFENSE)

    this.victoryStatusBar.name = Component.empty()
      .withStyle(ChatFormatting.BOLD)
      .append(
        Component.literal(teamOffense.displayName)
          .withStyle(teamOffense.color)
      )
      .append("   ")
      .append(
        Component.literal(teamOffense.victoryPoints.toString())
          .withStyle(teamOffense.color)
      )
      .append(
        Component.literal(" - ")
          .withStyle(ChatFormatting.WHITE)
      )
      .append(
        Component.literal(teamDefense.victoryPoints.toString())
          .withStyle(teamDefense.color)
      )
      .append("   ")
      .append(
        Component.literal(teamDefense.displayName)
          .withStyle(teamDefense.color)
      )

    this.victoryStatusBar.max = teamOffense.victoryPoints + teamDefense.victoryPoints
    this.victoryStatusBar.value = teamOffense.victoryPoints

    for (player in this.server.playerList.players)
      this.victoryStatusBar.addPlayer(player)

    this.teams.forEach { team ->
      if (team.incomeStep == TEAM_INCOME_STAGES.size-1)
        return@forEach

      val nextIncomeStepIndex = team.incomeStep+1
      val nextIncomeStep = TEAM_INCOME_STAGES[nextIncomeStepIndex]

      val threshold = nextIncomeStep.pointsThreshold
      if (team.victoryPoints <= threshold) {
        team.incomeStep = nextIncomeStepIndex
        team.income = nextIncomeStep.income

        val messageTranslationKey = nextIncomeStep.messages.random()
        val message = Component.translatable(messageTranslationKey,
          Component.literal(team.displayName).withStyle(team.color))
        this.server.playerList.players.forEach { it.sendSystemMessage(message) }
      }
    }
  }

  fun tick() {
    for (player in this.server.playerList.players) {
      if (this.gameIsActive) {
        player.foodData.foodLevel = 20
        player.foodData.setExhaustion(0.0f)
        player.foodData.setSaturation(20.0f)
      }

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

    this.teams.forEach { team -> team.tick(this.gameIsActive) }

    --this.ticksBeforeNextForceSync
    if (this.ticksBeforeNextForceSync > 0) {
      this.doNetworkSync()
    }
    else {
      this.doNetworkSync(force = true)
      this.ticksBeforeNextForceSync = FORCE_NETWORK_SYNC_INTERVAL
    }
  }

  private fun doNetworkSync(force: Boolean = false) {
    val playersToSync =
      if (force) this.server.playerList.players.map { PlayerDataController.getPlayerSyncData(it) }
      else PlayerDataController.getAllDirtySyncDataEntries()

    playersToSync.forEach { syncData ->
      val player = this.server.playerList.getPlayer(syncData.playerUUID) ?: return
      NetworkController.sendPacketToPlayer(player, syncData.toSyncPacket())
      syncData.isDirty = false
    }

    if (this.syncData.isDirty || force) {
      val packet = this.syncData.toSyncPacket()
      this.server.playerList.players.forEach { NetworkController.sendPacketToPlayer(it, packet) }
      this.syncData.isDirty = false
    }

    this.teams.forEach { team ->
      val syncData = team.syncData
      if (force || syncData.isDirty) {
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

  private fun forcePlayerToStayInZone(player: ServerPlayer, zone: Zone) {
    val playerPosition = player.position()
    val vehicle = player.vehicle

    if (vehicle != null) {
      //
      // Player is inside a vehicle.
      // Apply a bounce instead of teleporting.
      //

      val position = vehicle.position()

      if (zone.isPointInZone(position.x, position.y, position.z)) {
        return
      }

      val destination = zone.findClosestPointInside(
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

    if (!zone.isPointInZone(playerPosition.x, playerPosition.y, playerPosition.z)) {
      val destination = zone.findClosestPointInside(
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
  fun onPlayerMoved(player: ServerPlayer, previousPosition: Vec3) {
    if (!this.gameIsActive)
      return

    //
    // Do everything that can modify player's position first
    //

    this.forcePlayerToStayInZone(player, this.mapZone)

    val playersTeam = this.getPlayersTeam(player)
    if (playersTeam != null && this.preparationActive) {
      this.forcePlayerToStayInZone(player, playersTeam.shopZone)
    }

    for (team in this.teams) {
      if (team.isPlayerInTeam(player))
        continue

      this.checkPlayerForOppositeTeamBaseBounds(player, team.exclusiveZone)
    }

    val playerData = PlayerDataController.getPlayerVars(player)
    val playerSyncData = PlayerDataController.getPlayerSyncData(player)

    playerData.isInsideCapturePoint = this.capturePointZone.isPointInZone(player.x, player.y, player.z)

    if (playersTeam != null) {
      playerSyncData.isCanUseShop = playersTeam.shopZone.isPointInZone(player.x, player.y, player.z)
    }
  }

  private fun transformAllPlayersStacks(player: ServerPlayer, transformer: (ItemStack) -> ItemStack) {
    val inventory = player.inventory

    for (slot in 0 until inventory.containerSize) {
      val stack = inventory.getItem(slot)
      inventory.setItem(slot, transformer(stack))
    }

    CuriosApi.getCuriosInventory(player).ifPresent { curios ->
      for ((slotType, slotHandler) in curios.curios) {
        val stacks = slotHandler.stacks

        for (slot in 0 until stacks.slots) {
          curios.setEquippedCurio(slotType, slot, transformer(stacks.getStackInSlot(slot)))
        }

        val cosmeticStacks = slotHandler.cosmeticStacks

        for (slot in 0 until cosmeticStacks.slots) {
          cosmeticStacks.setStackInSlot(slot, transformer(cosmeticStacks.getStackInSlot(slot)))
        }
      }
    }
  }

  private fun deletePlayerOnDeath(player: ServerPlayer) {
    fun shouldDelete(stack: ItemStack): Boolean {
      return !stack.isEmpty && stack.tag?.getBoolean(DELETE_ON_DEATH_TAG) == true
    }

    this.transformAllPlayersStacks(player) { stack ->
      if (shouldDelete(stack)) ItemStack.EMPTY else stack
    }
  }

  private fun removePlayerSpecificTagsFromItemsOnDeath(player: ServerPlayer) {
    val tagsToRemove = arrayOf(InventoryLocks.BOUND_TAG, InventoryLocks.FIXED_TAG)

    this.transformAllPlayersStacks(player) { stack ->
      if (stack.isEmpty || stack.tag?.getBoolean(IGNORE_ON_DEATH_TAG) == true) stack
      else stack.copy().apply {
        if (this.tag != null)
          tagsToRemove.forEach { this.tag!!.remove(it) }
      }
    }
  }

  fun processPlayerDeath(player: ServerPlayer, source: DamageSource) {
    if (!this.gameIsActive)
      return

    this.deletePlayerOnDeath(player)
    this.removePlayerSpecificTagsFromItemsOnDeath(player)

    player.inventoryMenu.broadcastChanges()

    if (player.containerMenu !== player.inventoryMenu) {
      player.containerMenu.broadcastChanges()
    }

    player.persistentData.remove(InventoryLocks.FIXED_DATA)
    player.persistentData.remove(InventoryLocks.PENDING_DATA)

    val playersTeam = this.getPlayersTeam(player) ?: return

    val killer = source.entity
    val killersTeam = if (killer is Player) this.getPlayersTeam(killer) else null
    val isSuicide = killer == null || killer == player

    val deathMessageKey: String =
      if (isSuicide) { "militarygames.death_messages.suicide" }
      else {
        if (killer !is Player) { "militarygames.death_messages.killed.by_entity" }
        else {
          if (killersTeam == null) { "militarygames.death_messages.killed.by_neutral" }
          else if (killersTeam.teamSide == playersTeam.teamSide) { "militarygames.death_messages.killed.by_teammate" }
          else { "militarygames.death_messages.killed.by_enemy" }
        }
      }

    val playerName = player.name
    val killerName = killer?.name ?: Component.translatable("militarygames.unknown_name")

    val component = Component.translatable(chooseRandomTranslationKey(deathMessageKey),
      playerName, killerName, PLAYER_KILL_REWARD)
    playersTeam.getPlayers().forEach { it.sendSystemMessage(component) }

    if (killersTeam != null && killersTeam != playersTeam) {
      val component = Component.translatable(chooseRandomTranslationKey("militarygames.kill_messages"),
        killerName, playerName, PLAYER_KILL_REWARD)
      killersTeam.getPlayers().forEach { it.sendSystemMessage(component) }
    }

    this.takeVictoryPoints(playersTeam, PLAYER_KILL_REWARD)
  }

  private fun playPlayerSpawnSound(player: ServerPlayer) {
    player.playSound(ModSounds.SPAWN.get())
  }

  fun processPlayerRespawn(player: ServerPlayer) {
    if (!this.gameIsActive)
      return

    this.setupPlayersInventory(player)
    this.playPlayerSpawnSound(player)
  }

  fun syncTeamDataWithPlayer(player: ServerPlayer) {
    val team = this.getPlayersTeam(player) ?: return
    val syncData = team.syncData
    NetworkController.sendPacketToPlayer(player, syncData.toSyncPacket())
  }

  fun initialDataSyncWithPlayer(player: ServerPlayer) {
    val syncData = PlayerDataController.getPlayerSyncData(player)
    NetworkController.sendPacketToPlayer(player, syncData.toSyncPacket())
    NetworkController.sendPacketToPlayer(player, this.syncData.toSyncPacket())
    this.syncTeamDataWithPlayer(player)
  }
}