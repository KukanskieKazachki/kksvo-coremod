package org.kukankazak.militarygames.client

import com.mojang.blaze3d.platform.InputConstants
import net.minecraft.client.KeyMapping
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.client.event.RegisterKeyMappingsEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import org.kukankazak.militarygames.TheMod
import org.lwjgl.glfw.GLFW

@Mod.EventBusSubscriber(
  modid = TheMod.MOD_ID,
  bus = Mod.EventBusSubscriber.Bus.MOD,
  value = [Dist.CLIENT]
)
object KeyMappings {
  val OPEN_SHOP = KeyMapping(
    "key.${TheMod.MOD_ID}.open_shop",
    InputConstants.Type.KEYSYM,
    GLFW.GLFW_KEY_B,
    "key.categories.${TheMod.MOD_ID}"
  )

  @SubscribeEvent
  fun registerKeyMappings(event: RegisterKeyMappingsEvent) {
    event.register(OPEN_SHOP)
  }
}
