package org.kukankazak.militarygames.network.packets.s2c

import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component
import org.kukankazak.militarygames.client.gui.screens.ShopScreen

data class ShopSetErrorStringS2CPacket(
  val errorInfo: Component
) {
  fun handleOnClient() {
    Minecraft.getInstance().execute {
      val screen = Minecraft.getInstance().screen
      if (screen is ShopScreen) {
        screen.errorString = this.errorInfo
      }
    }
  }
}
