package org.kukankazak.militarygames.server

import net.minecraftforge.event.RegisterCommandsEvent
import net.minecraftforge.event.TickEvent
import net.minecraftforge.event.server.ServerStartingEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.server.commands.MainCommand

@Mod.EventBusSubscriber(
  modid = TheMod.MOD_ID,
  bus = Mod.EventBusSubscriber.Bus.FORGE
)
object ServerMod {
  private var theGame: ActiveGame? = null

  @SubscribeEvent
  fun onServerStarting(event: ServerStartingEvent) {
    TheMod.LOGGER.info("Minecraft server is starting")

    this.theGame = ActiveGame(event.server)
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
