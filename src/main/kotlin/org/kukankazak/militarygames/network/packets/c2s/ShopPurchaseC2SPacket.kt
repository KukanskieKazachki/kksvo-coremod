package org.kukankazak.militarygames.network.packets.c2s

data class ShopPurchaseC2SPacket(
  val itemId: String,
  val quantity: Int
)
