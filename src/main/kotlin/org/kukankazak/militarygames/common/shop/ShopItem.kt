package org.kukankazak.militarygames.common.shop

import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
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
  val teams: Set<TeamSide>,

  var iconIsEntity: Boolean,
  var iconItemOrEntityId: ResourceLocation
) {
  fun getNameComponent(): Component {
    return Component.translatable("militarygames.shop.item.${this.id}.name")
  }

  fun getDescriptionComponent(): Component {
    return Component.translatable("militarygames.shop.item.${this.id}.description")
  }
}
