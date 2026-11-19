package org.kukankazak.militarygames.common

import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent
import org.kukankazak.militarygames.TheMod

@Mod.EventBusSubscriber(
  modid = TheMod.MOD_ID,
  bus = Mod.EventBusSubscriber.Bus.MOD
)
object CommonMod {
  @JvmStatic
  @SubscribeEvent
  fun onCommonSetup(event: FMLCommonSetupEvent) {
    TheMod.LOGGER.info("Common setup")
  }
}
