package org.kukankazak.militarygames.common.shop

import org.kukankazak.militarygames.common.TeamSide

object ShopCatalog {
  private val items = listOf(
    ShopItem(
      id = TODO(),
      category = TODO(),
      cost = TODO(),
      batchSize = TODO(),
      needs = TODO(),
      teams = TODO()
    ),

    ////                 ////
    ////     Weapons     ////
    ////                 ////

    //
    // Handguns
    //

    ShopItem(
      id = "taser",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.ENERGY
      )
    ),

    ShopItem(
      id = "grach",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.PISTOL_AMMO
      ),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "glock17",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.PISTOL_AMMO
      ),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "colt1911",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.PISTOL_AMMO
      ),
      teams = setOf(TeamSide.DEFENSE)
    ),

    //
    // Riffles
    //

    ShopItem(
      id = "ak12",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.RIFFLE_AMMO
      ),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "m4a1",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.RIFFLE_AMMO
      ),
      teams = setOf(TeamSide.DEFENSE)
    ),

    //
    // Shotguns
    //

    ShopItem(
      id = "m870",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.SHOTGUN_AMMO
      )
    ),

    //
    // Machine guns
    //

    ShopItem(
      id = "rpk",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.RIFFLE_AMMO
      )
    ),

    //
    // Sniper riffles
    //

    ShopItem(
      id = "svd",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.SNIPER_AMMO
      )
    ),

    //
    // Rocket launchers
    //

    ShopItem(
      id = "rpg7",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.RPG_ROCKET_YASIN_105_TBG,
        ShopItemNeed.RPG_ROCKET_PG_7VM
      )
    ),

    ShopItem(
      id = "igla",
      category = ShopCategory.WEAPONS,
      cost = TODO(),
      needs = listOf(
        ShopItemNeed.MEDIUM_ANTI_AIR_MISSILE
      )
    ),
  )

  private val itemsById = items.associateBy { it.id }

  fun getAll(): List<ShopItem> = items
  fun get(id: String): ShopItem? = itemsById[id]
}
