package org.kukankazak.militarygames.common.sounds

import net.minecraft.resources.ResourceLocation
import net.minecraft.sounds.SoundEvent
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries
import net.minecraftforge.registries.RegistryObject
import org.kukankazak.militarygames.TheMod

object ModSounds {
  val SOUND_EVENTS: DeferredRegister<SoundEvent> =
    DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, TheMod.MOD_ID)

  val CADILLAC: RegistryObject<SoundEvent> =
    SOUND_EVENTS.register("cadillac") {
      SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "cadillac"))
    }

  val CASH: RegistryObject<SoundEvent> =
    SOUND_EVENTS.register("cash") {
      SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "cash"))
    }

  val DULO: RegistryObject<SoundEvent> =
    SOUND_EVENTS.register("dulo") {
      SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "dulo"))
    }

  val SAD: RegistryObject<SoundEvent> =
    SOUND_EVENTS.register("sad") {
      SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "sad"))
    }

  val SPAWN: RegistryObject<SoundEvent> =
    SOUND_EVENTS.register("spawn") {
      SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "spawn"))
    }
}
