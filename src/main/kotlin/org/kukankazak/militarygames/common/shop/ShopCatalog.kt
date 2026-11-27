package org.kukankazak.militarygames.common.shop

import org.kukankazak.militarygames.common.TeamSide

object ShopCatalog {
  private val items = listOf(
    ////                 ////
    ////     Weapons     ////
    ////                 ////

    //
    // Handguns
    //

    ShopItem(
      id = "grach",
      category = ShopCategory.WEAPONS,
      cost = 0,
      needs = listOf(
        ShopItemNeed.PISTOL_AMMO
      ),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "glock17",
      category = ShopCategory.WEAPONS,
      cost = 0,
      needs = listOf(
        ShopItemNeed.PISTOL_AMMO
      ),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "colt1911",
      category = ShopCategory.WEAPONS,
      cost = 0,
      needs = listOf(
        ShopItemNeed.PISTOL_AMMO
      ),
      teams = setOf(TeamSide.DEFENSE)
    ),

    //
    // Rifles
    //

    ShopItem(
      id = "ak12",
      category = ShopCategory.WEAPONS,
      cost = 0,
      needs = listOf(
        ShopItemNeed.RIFLE_AMMO
      ),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "m4a1",
      category = ShopCategory.WEAPONS,
      cost = 0,
      needs = listOf(
        ShopItemNeed.RIFLE_AMMO
      ),
      teams = setOf(TeamSide.DEFENSE)
    ),

    //
    // Shotguns
    //

    ShopItem(
      id = "m870",
      category = ShopCategory.WEAPONS,
      cost = 0,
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
      cost = 0,
      needs = listOf(
        ShopItemNeed.RIFLE_AMMO
      )
    ),

    //
    // Sniper rifles
    //

    ShopItem(
      id = "svd",
      category = ShopCategory.WEAPONS,
      cost = 0,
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
      cost = 0,
      needs = listOf(
        ShopItemNeed.RPG_ROCKET_YASIN_105_TBG,
        ShopItemNeed.RPG_ROCKET_PG_7VM
      )
    ),

    ShopItem(
      id = "igla",
      category = ShopCategory.WEAPONS,
      cost = 0,
      needs = listOf(
        ShopItemNeed.MEDIUM_ANTI_AIR_MISSILE
      )
    ),

    ////                    ////
    ////     Ammunition     ////
    ////                    ////

    ShopItem(
      id = "pistol_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 0,
      fulfills = listOf(
        ShopItemNeed.PISTOL_AMMO
      )
    ),

    ShopItem(
      id = "rifle_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 0,
      fulfills = listOf(
        ShopItemNeed.RIFLE_AMMO
      )
    ),

    ShopItem(
      id = "shotgun_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 0,
      fulfills = listOf(
        ShopItemNeed.SHOTGUN_AMMO
      )
    ),

    ShopItem(
      id = "sniper_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 0,
      fulfills = listOf(
        ShopItemNeed.SNIPER_AMMO
      )
    ),

    ShopItem(
      id = "medium_anti_air_missile",
      category = ShopCategory.AMMUNITION,
      cost = 0,
      fulfills = listOf(
        ShopItemNeed.MEDIUM_ANTI_AIR_MISSILE
      )
    ),

    ShopItem(
      id = "rpg_rocket_yasin_105_tbg",
      category = ShopCategory.AMMUNITION,
      cost = 0,
      fulfills = listOf(
        ShopItemNeed.RPG_ROCKET_YASIN_105_TBG
      )
    ),

    ShopItem(
      id = "rpg_rocket_pg_7vm",
      category = ShopCategory.AMMUNITION,
      cost = 0,
      fulfills = listOf(
        ShopItemNeed.RPG_ROCKET_PG_7VM
      )
    ),

    ////                ////
    ////     Blocks     ////
    ////                ////

    ShopItem(
      id = "sandbag",
      category = ShopCategory.BLOCKS,
      cost = 0
    ),

    ShopItem(
      id = "steel_block",
      category = ShopCategory.BLOCKS,
      cost = 0
    ),

    ShopItem(
      id = "barbed_wire",
      category = ShopCategory.BLOCKS,
      cost = 0
    ),

    ShopItem(
      id = "dragon_teeth",
      category = ShopCategory.BLOCKS,
      cost = 0
    ),

    ShopItem(
      id = "charging_station",
      category = ShopCategory.BLOCKS,
      cost = 0
    ),
  )

  private val itemsById = items.associateBy { it.id }

  fun getAll(): List<ShopItem> = items
  fun get(id: String): ShopItem? = itemsById[id]
}
