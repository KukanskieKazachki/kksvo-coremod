package org.kukankazak.militarygames.network.packets.s2c

import net.minecraft.client.Minecraft
import org.kukankazak.militarygames.client.gui.screens.ShopScreen

class ShopOpenS2CPacket {
  fun handle() {
    Minecraft.getInstance().execute {
      Minecraft.getInstance().setScreen(ShopScreen())
    }
  }
}
