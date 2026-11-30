package org.kukankazak.militarygames

import net.minecraftforge.fml.common.Mod
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import org.kukankazak.militarygames.client.sounds.ModSounds
import org.kukankazak.militarygames.network.NetworkController
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(TheMod.MOD_ID)
class TheMod {
  companion object {
    const val MOD_ID = "kukankazak_militarygames"

    val LOGGER: Logger = LogManager.getLogger(MOD_ID)
  }

  init {
    NetworkController.register()
    ModSounds.SOUND_EVENTS.register(MOD_BUS)
  }
}
