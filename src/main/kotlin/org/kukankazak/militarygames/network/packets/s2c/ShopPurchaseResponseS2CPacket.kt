package org.kukankazak.militarygames.network.packets.s2c

import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component
import org.kukankazak.militarygames.client.gui.screens.ShopScreen

data class ShopPurchaseResponseS2CPacket(
  val isSuccess: Boolean,
  val infoString: Component
) {
  fun handleOnClient() {
    Minecraft.getInstance().execute {
      val screen = Minecraft.getInstance().screen
      if (screen is ShopScreen) {
        screen.processPurchaseResponse(this.isSuccess, this.infoString)
      }
    }
  }
}
