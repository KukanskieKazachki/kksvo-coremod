package org.kukankazak.militarygames.network.packets.c2s

import net.minecraft.server.level.ServerPlayer
import org.kukankazak.militarygames.common.shop.ShopCatalog
import org.kukankazak.militarygames.server.gamemode.shop.ShopService

data class ShopPurchaseC2SPacket(
  val itemId: String,
  val quantity: Int
) {
  fun handleOnServer(sender: ServerPlayer) {
    val item = ShopCatalog.get(this.itemId) ?: return
    ShopService.processItemPurchase(sender, item, this.quantity)
  }
}
