package org.kukankazak.militarygames.network.packets.s2c

import net.minecraft.client.Minecraft
import org.kukankazak.militarygames.client.gui.screens.ShopScreen
import org.kukankazak.militarygames.common.TeamSide

class ShopOpenS2CPacket(
  val teamSide: TeamSide
) {
  fun handleOnClient() {
    Minecraft.getInstance().execute {
      Minecraft.getInstance().setScreen(ShopScreen(this.teamSide))
    }
  }
}
