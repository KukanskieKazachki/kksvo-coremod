package org.kukankazak.militarygames.network.packets.s2c

import net.minecraft.client.Minecraft
import org.kukankazak.militarygames.client.data.players.ClientPlayerSyncData
import org.kukankazak.militarygames.client.gui.screens.ShopScreen

data class SyncPlayerDataS2CPacket(
  val isOnCapturePoint: Boolean
) {
  fun handleOnClient() {
    ClientPlayerSyncData.updateFromSyncPacket(this)
  }
}
