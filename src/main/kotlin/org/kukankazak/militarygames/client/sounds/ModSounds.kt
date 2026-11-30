package org.kukankazak.militarygames.client.sounds

import net.minecraft.client.Minecraft
import net.minecraft.client.resources.sounds.SimpleSoundInstance
import net.minecraft.resources.ResourceLocation
import net.minecraft.sounds.SoundEvent
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries
import net.minecraftforge.registries.RegistryObject
import org.kukankazak.militarygames.TheMod

object ModSounds {
  val SOUND_EVENTS: DeferredRegister<SoundEvent> =
    DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, TheMod.MOD_ID)

  val CASH: RegistryObject<SoundEvent> =
    SOUND_EVENTS.register("cash") {
      SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "cash"))
    }

  val SAD: RegistryObject<SoundEvent> =
    SOUND_EVENTS.register("sad") {
      SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "sad"))
    }

  fun playForUI(sound: RegistryObject<SoundEvent>, volume: Float = 1.0f, pitch: Float = 1.0f) {
    Minecraft.getInstance().soundManager.play(SimpleSoundInstance.forUI(sound.get(), volume, pitch))
  }
}