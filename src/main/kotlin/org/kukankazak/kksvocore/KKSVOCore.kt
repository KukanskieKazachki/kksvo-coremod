package org.kukankazak.kksvocore

import net.minecraft.client.Minecraft
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent
import org.apache.logging.log4j.Level
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import thedarkcolour.kotlinforforge.forge.MOD_BUS
import thedarkcolour.kotlinforforge.forge.runForDist

@Mod(KKSVOCore.ID)
object KKSVOCore {
  const val ID = "kksvocore"

  val LOGGER: Logger = LogManager.getLogger(ID)

  init {
    LOGGER.log(Level.INFO, "Hello world!")

    val obj = runForDist(
      clientTarget = {
        MOD_BUS.addListener(::onClientSetup)
        Minecraft.getInstance()
      },
      serverTarget = {
        MOD_BUS.addListener(::onServerSetup)
        "test"
      })

    println(obj)
  }

  private fun onClientSetup(event: FMLClientSetupEvent) {
    LOGGER.log(Level.INFO, "Initializing client...")
  }

  private fun onServerSetup(event: FMLDedicatedServerSetupEvent) {
    LOGGER.log(Level.INFO, "Server starting...")
  }
}