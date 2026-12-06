package org.kukankazak.militarygames.client.sounds

import net.minecraft.client.Minecraft
import net.minecraft.client.resources.sounds.SimpleSoundInstance
import net.minecraft.sounds.SoundEvent
import net.minecraftforge.registries.RegistryObject

fun playSoundForUI(sound: RegistryObject<SoundEvent>, volume: Float = 1.0f, pitch: Float = 1.0f) {
  Minecraft.getInstance().soundManager.play(SimpleSoundInstance.forUI(sound.get(), volume, pitch))
}
