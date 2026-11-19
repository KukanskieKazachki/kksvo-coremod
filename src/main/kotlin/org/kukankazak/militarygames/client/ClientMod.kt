package org.kukankazak.militarygames.client

import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent
import org.kukankazak.militarygames.TheMod

@Mod.EventBusSubscriber(
  modid = TheMod.MOD_ID,
  bus = Mod.EventBusSubscriber.Bus.MOD,
  value = [Dist.CLIENT]
)
object ClientMod {
  @SubscribeEvent
  fun onClientSetup(event: FMLClientSetupEvent) {
    TheMod.LOGGER.info("Client setup")
  }
}
