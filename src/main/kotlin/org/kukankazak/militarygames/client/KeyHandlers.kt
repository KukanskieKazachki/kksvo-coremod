package org.kukankazak.militarygames.client

import net.minecraft.ChatFormatting
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component
import org.kukankazak.militarygames.client.data.players.ClientPlayerSyncData
import org.kukankazak.militarygames.client.data.teams.ClientTeamSyncData
import org.kukankazak.militarygames.client.gui.screens.ShopScreen

object KeyHandlers {
  fun tick() {
    this.onPressed(KeyMappings.OPEN_SHOP) {
      val minecraft = Minecraft.getInstance()

      if (minecraft.connection == null || minecraft.player == null)
        return@onPressed

      val canUseShop = ClientPlayerSyncData.isCanUseShop
      if (canUseShop) {
        minecraft.setScreen(ShopScreen(ClientTeamSyncData.teamSide))
      }
      else {
        minecraft.gui.setOverlayMessage(
          // FIXME use another translation key for that?
          Component.translatable("militarygames.shop.purchase_response.failure.outside_shop_zone")
            .withStyle(ChatFormatting.RED),
          false
        )
      }
    }
  }

  private fun onPressed(mapping: KeyMapping, handler: () -> Unit) {
    while (mapping.consumeClick()) {
      handler()
    }
  }
}