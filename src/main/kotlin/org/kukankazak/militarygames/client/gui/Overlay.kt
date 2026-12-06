package org.kukankazak.militarygames.client.gui

import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.network.chat.Component
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.client.data.players.ClientPlayerSyncData

@Mod.EventBusSubscriber(
  modid = TheMod.MOD_ID,
  bus = Mod.EventBusSubscriber.Bus.MOD,
  value = [Dist.CLIENT]
)
object Overlay {
  @SubscribeEvent
  fun registerOverlays(event: RegisterGuiOverlaysEvent) {
    event.registerAboveAll("kkmg_overlay") {
      _, guiGraphics, _, screenWidth, screenHeight
        -> renderOverlay(guiGraphics, screenWidth, screenHeight)
    }
  }

  private fun renderOverlay(guiGraphics: GuiGraphics, screenWidth: Int, screenHeight: Int) {
    if (ClientPlayerSyncData.isInsideCapturePoint) {
      val text = Component.translatable("militarygames.inside_capture_zone")
      guiGraphics.drawString(
        Minecraft.getInstance().font,
        text,
        5, 5,
        0xFFFFFF,
        true
      )
    }
  }
}