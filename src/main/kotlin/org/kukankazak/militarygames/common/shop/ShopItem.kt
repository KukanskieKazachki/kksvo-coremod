package org.kukankazak.militarygames.common.shop

import org.kukankazak.militarygames.common.TeamSide

data class ShopItem(
  // Unique identifier
  val id: String,

  // Item category
  val category: ShopCategory,

  // Cost per batch
  val cost: Int,

  // How many items is in a batch
  val batchSize: Int = 1,

  // List of things this item needs
  val needs: List<ShopItemNeed> = emptyList(),

  // List of needs this item fulfills
  val fulfills: List<ShopItemNeed> = emptyList(),

  // What teams are allowed to buy it. The item is available for any team if list is empty
  val teams: Set<TeamSide> = emptySet()
)
