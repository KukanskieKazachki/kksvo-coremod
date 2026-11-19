package org.kukankazak.militarygames.server

import net.minecraftforge.event.RegisterCommandsEvent
import net.minecraftforge.event.TickEvent
import net.minecraftforge.event.server.ServerStartingEvent
import net.minecraftforge.event.server.ServerStoppingEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.server.commands.MainCommand
import org.kukankazak.militarygames.server.gamemode.Game

@Mod.EventBusSubscriber(
  modid = TheMod.MOD_ID,
  bus = Mod.EventBusSubscriber.Bus.FORGE
)
object ServerMod {
  var theGame: Game? = null

  @SubscribeEvent
  fun onServerStarting(event: ServerStartingEvent) {
    TheMod.LOGGER.info("Minecraft server is starting")

    if (this.theGame != null) {
      TheMod.LOGGER.error("Another server instance already running in the current process?")
      throw IllegalStateException("Game already exists")
    }

    this.theGame = Game(event.server)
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
}
