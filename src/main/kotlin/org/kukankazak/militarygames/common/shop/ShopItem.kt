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

  // List of items this item needs (e.g. list of ammo required for weapon/vehicle).
  //
  // List should contain IDs of other items or any of special IDs:
  //  - "energy": This item needs to be charged at the charging station
  val needs: List<ShopItemNeed> = emptyList(),

  // What teams are allowed to buy it. The item is available for any team if list is empty
  val teams: Set<TeamSide> = emptySet()
)
