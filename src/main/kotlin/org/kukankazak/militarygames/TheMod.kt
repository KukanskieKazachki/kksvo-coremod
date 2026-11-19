package org.kukankazak.militarygames

import net.minecraftforge.fml.common.Mod
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger

@Mod(TheMod.MOD_ID)
object TheMod {
  const val MOD_ID = "kukankazak_militarygames"

  //
  // Logger instance
  //
  val LOGGER: Logger = LogManager.getLogger(MOD_ID)
}
