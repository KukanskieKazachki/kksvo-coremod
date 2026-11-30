package org.kukankazak.militarygames.network.packets.c2s

import net.minecraft.server.level.ServerPlayer

data class ShopPurchaseC2SPacket(
  val itemId: String,
  val quantity: Int
) {
  fun handleOnServer(sender: ServerPlayer) {

  }
}
