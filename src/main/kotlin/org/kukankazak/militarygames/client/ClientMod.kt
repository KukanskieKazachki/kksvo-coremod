package org.kukankazak.militarygames.client

import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.client.event.ClientPlayerNetworkEvent
import net.minecraftforge.event.TickEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.client.sounds.playSoundForUI
import org.kukankazak.militarygames.common.sounds.ModSounds

@Mod.EventBusSubscriber(
  modid = TheMod.MOD_ID,
  bus = Mod.EventBusSubscriber.Bus.FORGE,
  value = [Dist.CLIENT]
)
object ClientMod {
  @SubscribeEvent
  fun onClientTick(event: TickEvent.ClientTickEvent) {
    if (event.phase != TickEvent.Phase.END) return

    KeyHandlers.tick()
  }
}
