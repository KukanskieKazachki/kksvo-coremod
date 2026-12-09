package org.kukankazak.militarygames.server

import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.phys.Vec3
import net.minecraftforge.event.RegisterCommandsEvent
import net.minecraftforge.event.TickEvent
import net.minecraftforge.event.entity.living.LivingDeathEvent
import net.minecraftforge.event.entity.player.PlayerEvent
import net.minecraftforge.event.server.ServerStartingEvent
import net.minecraftforge.event.server.ServerStoppingEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.LogicalSide
import net.minecraftforge.fml.common.Mod
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.server.commands.MainCommand
import org.kukankazak.militarygames.server.gamemode.KKGame
import org.kukankazak.militarygames.server.data.players.PlayerDataController
import java.util.UUID

@Mod.EventBusSubscriber(
  modid = TheMod.MOD_ID,
  bus = Mod.EventBusSubscriber.Bus.FORGE
)
object ServerMod {
  var theGame: KKGame? = null

  private val previousPlayerPositions = mutableMapOf<UUID, Vec3>()

  @SubscribeEvent
  fun onServerStarting(event: ServerStartingEvent) {
    TheMod.LOGGER.info("Minecraft server is starting")

    if (this.theGame != null) {
      TheMod.LOGGER.error("Another server instance already running in the current process?")
      throw IllegalStateException("Game already exists")
    }

    this.theGame = KKGame(event.server)
  }

  @SubscribeEvent
  fun onServerStopping(event: ServerStoppingEvent) {
    this.theGame = null
  }

  @SubscribeEvent
  fun onRegisterCommands(event: RegisterCommandsEvent) {
    val dispatcher = event.dispatcher

    MainCommand.register(dispatcher)
  }

  @SubscribeEvent
  fun onServerTick(event: TickEvent.ServerTickEvent) {
    if (event.phase != TickEvent.Phase.END)
      return

    this.theGame?.tick()
  }

  @SubscribeEvent
  fun onPlayerTick(event: TickEvent.PlayerTickEvent) {
    if (event.phase != TickEvent.Phase.END)
      return

    if (event.side != LogicalSide.SERVER)
      return

    val player = event.player as? ServerPlayer ?: return

    var previousPosition = previousPlayerPositions[player.uuid]
    if (previousPosition != null) {
      if (previousPosition.distanceToSqr(player.position()) < 1.0E-8)
        return
    }
    else {
      previousPosition = player.position()
    }

    theGame?.onPlayerMoved(player, previousPosition)

    // Handler might modify player's position
    previousPlayerPositions[player.uuid] = player.position()
  }

  @SubscribeEvent
  fun onLivingDeath(event: LivingDeathEvent) {
    val entity = event.entity
    if (entity is ServerPlayer) {
      this.theGame?.processPlayerDeath(entity, event.source)
    }
  }

  @SubscribeEvent
  fun onPlayerRespawn(event: PlayerEvent.PlayerRespawnEvent) {
    if (event.isEndConquered) return
    val entity = event.entity
    if (entity is ServerPlayer) {
      this.theGame?.processPlayerRespawn(entity)
    }
  }

  @SubscribeEvent
  fun onPlayerLogIn(event: PlayerEvent.PlayerLoggedInEvent) {
    val entity = event.entity
    if (entity is ServerPlayer) {
      this.theGame?.initialDataSyncWithPlayer(entity)
    }
  }

  @SubscribeEvent
  fun onPlayerLogOut(event: PlayerEvent.PlayerLoggedOutEvent) {
    PlayerDataController.onPlayerDisconnect(event.entity)
  }
}
