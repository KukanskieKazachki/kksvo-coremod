package org.kukankazak.militarygames.common.shop

import org.kukankazak.militarygames.common.TeamSide

data class ShopItem(
  // Unique identifier
  val id: String,

  // Item category
  val category: ShopCategory,

  // Cost per batch
  val cost: Double,

  // List of other item IDs this item uses
  val uses: Set<String>,

  // What teams are allowed to buy it
  val teams: Set<TeamSide>
)
