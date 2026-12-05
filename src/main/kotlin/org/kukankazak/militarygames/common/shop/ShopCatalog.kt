package org.kukankazak.militarygames.common.shop

import net.minecraft.resources.ResourceLocation
import org.kukankazak.militarygames.common.TeamSide

//
// Catalog is hosted here:
//    https://docs.google.com/spreadsheets/d/1rWeydQ45YveSPoskEyAWd4pJj9MnFB0jZzTshXRg-lQ/edit?usp=sharing
//

object ShopCatalog {
  private val items = listOf(
    //
    // GENERATED BEGIN
    //

    ShopItem(
      id = "grach",
      category = ShopCategory.WEAPONS,
      cost = 100.0,
      uses = setOf("pistol_ammo_box"),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "glock17",
      category = ShopCategory.WEAPONS,
      cost = 200.0,
      uses = setOf("pistol_ammo_box"),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "colt1911",
      category = ShopCategory.WEAPONS,
      cost = 75.0,
      uses = setOf("pistol_ammo_box"),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "ak12",
      category = ShopCategory.WEAPONS,
      cost = 1000.0,
      uses = setOf("rifle_ammo_box"),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "m4a1",
      category = ShopCategory.WEAPONS,
      cost = 1000.0,
      uses = setOf("rifle_ammo_box"),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "m870",
      category = ShopCategory.WEAPONS,
      cost = 700.0,
      uses = setOf("shotgun_ammo_box"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "rpk",
      category = ShopCategory.WEAPONS,
      cost = 2500.0,
      uses = setOf("rifle_ammo_box"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "svd",
      category = ShopCategory.WEAPONS,
      cost = 1800.0,
      uses = setOf("sniper_ammo_box"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "rpg7",
      category = ShopCategory.WEAPONS,
      cost = 3000.0,
      uses = setOf("rpg_rocket_yasin_105_tbg","rpg_rocket_pg_7vm"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "pistol_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 30.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "rifle_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 60.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "shotgun_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 40.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "sniper_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "heavy_ammo",
      category = ShopCategory.AMMUNITION,
      cost = 4.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "grenade40mm",
      category = ShopCategory.AMMUNITION,
      cost = 15.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "vehicle_smoke",
      category = ShopCategory.AMMUNITION,
      cost = 10.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "medium_anti_air_missile",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "medium_anti_ground_missile",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "small_shell_ap",
      category = ShopCategory.AMMUNITION,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "small_shell_he",
      category = ShopCategory.AMMUNITION,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "small_shell_gs",
      category = ShopCategory.AMMUNITION,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "medium_shell_ap",
      category = ShopCategory.AMMUNITION,
      cost = 150.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "large_shell_ap",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "large_shell_he",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "large_shell_cm",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "large_shell_gs",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "large_shell_wp",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "medium_rocket_ap",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "medium_rocket_he",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "medium_rocket_cm",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "rpg_rocket_yasin_105_tbg",
      category = ShopCategory.AMMUNITION,
      cost = 120.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "rpg_rocket_pg_7vm",
      category = ShopCategory.AMMUNITION,
      cost = 120.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "mortar_shell",
      category = ShopCategory.AMMUNITION,
      cost = 50.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "mortar_shell_wp",
      category = ShopCategory.AMMUNITION,
      cost = 70.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "mortar_shell_smoke",
      category = ShopCategory.AMMUNITION,
      cost = 20.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "m2",
      category = ShopCategory.DEPLOYABLE,
      cost = 2000.0,
      uses = setOf("heavy_ammo"),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "dshk",
      category = ShopCategory.DEPLOYABLE,
      cost = 2000.0,
      uses = setOf("heavy_ammo"),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "mg3",
      category = ShopCategory.DEPLOYABLE,
      cost = 3000.0,
      uses = setOf("rifle_ammo_box"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "mortar",
      category = ShopCategory.DEPLOYABLE,
      cost = 500.0,
      uses = setOf("mortar_shell","mortar_shell_wp","mortar_shell_smoke"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "type63",
      category = ShopCategory.DEPLOYABLE,
      cost = 5000.0,
      uses = setOf("medium_rocket_ap","medium_rocket_he","medium_rocket_cm"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "tow",
      category = ShopCategory.DEPLOYABLE,
      cost = 8000.0,
      uses = setOf("medium_anti_ground_missile"),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "kornet",
      category = ShopCategory.DEPLOYABLE,
      cost = 8000.0,
      uses = setOf("medium_anti_ground_missile"),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "mk19",
      category = ShopCategory.DEPLOYABLE,
      cost = 5000.0,
      uses = setOf("grenade40mm"),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "ags17",
      category = ShopCategory.DEPLOYABLE,
      cost = 5000.0,
      uses = setOf("grenade40mm"),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "spg9",
      category = ShopCategory.DEPLOYABLE,
      cost = 4000.0,
      uses = setOf("medium_shell_ap"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "stugna_p_launcher",
      category = ShopCategory.DEPLOYABLE,
      cost = 3000.0,
      uses = setOf("medium_anti_ground_missile","stugna_p_control_panel"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "stugna_p_control_panel",
      category = ShopCategory.DEPLOYABLE,
      cost = 9000.0,
      uses = setOf("stugna_p_launcher"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "flag_ru",
      category = ShopCategory.BLOCKS,
      cost = 0.1,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "flag_ua",
      category = ShopCategory.BLOCKS,
      cost = 0.1,
      uses = emptySet(),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "scaffolding",
      category = ShopCategory.BLOCKS,
      cost = 0.25,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "acacia_planks",
      category = ShopCategory.BLOCKS,
      cost = 0.5,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "sandbag",
      category = ShopCategory.BLOCKS,
      cost = 10.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "netherite_block",
      category = ShopCategory.BLOCKS,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "barbed_wire",
      category = ShopCategory.BLOCKS,
      cost = 5.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "dragon_teeth",
      category = ShopCategory.BLOCKS,
      cost = 5.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "charging_station",
      category = ShopCategory.BLOCKS,
      cost = 1000.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "armor_plate",
      category = ShopCategory.OTHER,
      cost = 5.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "medical_kit",
      category = ShopCategory.OTHER,
      cost = 5.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "drone",
      category = ShopCategory.OTHER,
      cost = 500.0,
      uses = setOf("monitor","mortar_shell","rgo_grenade","c4"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "monitor",
      category = ShopCategory.OTHER,
      cost = 250.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "defuser",
      category = ShopCategory.OTHER,
      cost = 2.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "battery",
      category = ShopCategory.OTHER,
      cost = 10.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "small_battery_pack",
      category = ShopCategory.OTHER,
      cost = 50.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "medium_battery_pack",
      category = ShopCategory.OTHER,
      cost = 500.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "large_battery_pack",
      category = ShopCategory.OTHER,
      cost = 2000.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "towline",
      category = ShopCategory.OTHER,
      cost = 2.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "grenade",
      category = ShopCategory.OTHER,
      cost = 10.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "rgo_grenade",
      category = ShopCategory.OTHER,
      cost = 20.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "smoke_grenade",
      category = ShopCategory.OTHER,
      cost = 7.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "claymore",
      category = ShopCategory.OTHER,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "blu43b",
      category = ShopCategory.OTHER,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "tm62",
      category = ShopCategory.OTHER,
      cost = 500.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "ptkm1r",
      category = ShopCategory.OTHER,
      cost = 500.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "c4",
      category = ShopCategory.OTHER,
      cost = 1000.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "detonator",
      category = ShopCategory.OTHER,
      cost = 2.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "sodayo",
      category = ShopCategory.VEHICLES,
      cost = 2000.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "lav150",
      category = ShopCategory.VEHICLES,
      cost = 20000.0,
      uses = setOf("small_shell_ap","small_shell_he","small_shell_gs","rifle_ammo_box","vehicle_smoke"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "bradley",
      category = ShopCategory.VEHICLES,
      cost = 60000.0,
      uses = setOf("small_shell_ap","small_shell_he","small_shell_gs","rifle_ammo_box","medium_anti_ground_missile","vehicle_smoke"),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "bmp2",
      category = ShopCategory.VEHICLES,
      cost = 60000.0,
      uses = setOf("small_shell_ap","small_shell_he","small_shell_gs","rifle_ammo_box","medium_anti_ground_missile","vehicle_smoke"),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "abrams",
      category = ShopCategory.VEHICLES,
      cost = 150000.0,
      uses = setOf("large_shell_ap","large_shell_he","large_shell_cm","rifle_ammo_box","heavy_ammo","vehicle_smoke"),
      teams = setOf(TeamSide.DEFENSE)
    ),

    ShopItem(
      id = "t90a",
      category = ShopCategory.VEHICLES,
      cost = 150000.0,
      uses = setOf("large_shell_ap","large_shell_he","large_shell_cm","rifle_ammo_box","heavy_ammo","vehicle_smoke"),
      teams = setOf(TeamSide.OFFENSE)
    ),

    ShopItem(
      id = "archer",
      category = ShopCategory.VEHICLES,
      cost = 200000.0,
      uses = setOf("large_shell_ap","large_shell_he","large_shell_gs","large_shell_wp","heavy_ammo"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE)
    ),

    //
    // GENERATED END
    //
  )

  private val itemsById = items.associateBy { it.id }

  fun getAll(): Iterable<ShopItem> = items
  fun get(id: String): ShopItem? = itemsById[id]
}
