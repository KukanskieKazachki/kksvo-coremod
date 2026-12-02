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
      teams = setOf(TeamSide.OFFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "mp_443")
    ),

    ShopItem(
      id = "glock17",
      category = ShopCategory.WEAPONS,
      cost = 200.0,
      uses = setOf("pistol_ammo_box"),
      teams = setOf(TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "glock_17")
    ),

    ShopItem(
      id = "colt1911",
      category = ShopCategory.WEAPONS,
      cost = 75.0,
      uses = setOf("pistol_ammo_box"),
      teams = setOf(TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_1911")
    ),

    ShopItem(
      id = "ak12",
      category = ShopCategory.WEAPONS,
      cost = 1000.0,
      uses = setOf("rifle_ammo_box"),
      teams = setOf(TeamSide.OFFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "ak_12")
    ),

    ShopItem(
      id = "m4a1",
      category = ShopCategory.WEAPONS,
      cost = 1000.0,
      uses = setOf("rifle_ammo_box"),
      teams = setOf(TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_4")
    ),

    ShopItem(
      id = "m870",
      category = ShopCategory.WEAPONS,
      cost = 700.0,
      uses = setOf("shotgun_ammo_box"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_870")
    ),

    ShopItem(
      id = "rpk",
      category = ShopCategory.WEAPONS,
      cost = 2500.0,
      uses = setOf("rifle_ammo_box"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpk")
    ),

    ShopItem(
      id = "svd",
      category = ShopCategory.WEAPONS,
      cost = 1800.0,
      uses = setOf("sniper_ammo_box"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "svd")
    ),

    ShopItem(
      id = "rpg7",
      category = ShopCategory.WEAPONS,
      cost = 3000.0,
      uses = setOf("rpg_rocket_yasin_105_tbg","rpg_rocket_pg_7vm"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg")
    ),

    ShopItem(
      id = "pistol_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 30.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "handgun_ammo_box")
    ),

    ShopItem(
      id = "rifle_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 60.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "rifle_ammo_box")
    ),

    ShopItem(
      id = "shotgun_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 40.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "shotgun_ammo_box")
    ),

    ShopItem(
      id = "sniper_ammo_box",
      category = ShopCategory.AMMUNITION,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "sniper_ammo_box")
    ),

    ShopItem(
      id = "heavy_ammo",
      category = ShopCategory.AMMUNITION,
      cost = 4.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "heavy_ammo")
    ),

    ShopItem(
      id = "grenade40mm",
      category = ShopCategory.AMMUNITION,
      cost = 15.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "grenade_40mm")
    ),

    ShopItem(
      id = "vehicle_smoke",
      category = ShopCategory.AMMUNITION,
      cost = 10.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "vehicle_smoke_ammo")
    ),

    ShopItem(
      id = "medium_anti_air_missile",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_anti_air_missile")
    ),

    ShopItem(
      id = "medium_anti_ground_missile",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_anti_ground_missile")
    ),

    ShopItem(
      id = "small_shell_ap",
      category = ShopCategory.AMMUNITION,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_ap")
    ),

    ShopItem(
      id = "small_shell_he",
      category = ShopCategory.AMMUNITION,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_he")
    ),

    ShopItem(
      id = "small_shell_gs",
      category = ShopCategory.AMMUNITION,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_gs")
    ),

    ShopItem(
      id = "medium_shell_ap",
      category = ShopCategory.AMMUNITION,
      cost = 150.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_shell_ap")
    ),

    ShopItem(
      id = "large_shell_ap",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_ap")
    ),

    ShopItem(
      id = "large_shell_he",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_he")
    ),

    ShopItem(
      id = "large_shell_cm",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_cm")
    ),

    ShopItem(
      id = "large_shell_gs",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_gs")
    ),

    ShopItem(
      id = "large_shell_wp",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_wp")
    ),

    ShopItem(
      id = "medium_rocket_ap",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_ap")
    ),

    ShopItem(
      id = "medium_rocket_he",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_he")
    ),

    ShopItem(
      id = "medium_rocket_cm",
      category = ShopCategory.AMMUNITION,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_cm")
    ),

    ShopItem(
      id = "rpg_rocket_yasin_105_tbg",
      category = ShopCategory.AMMUNITION,
      cost = 120.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg_rocket_tbg")
    ),

    ShopItem(
      id = "rpg_rocket_pg_7vm",
      category = ShopCategory.AMMUNITION,
      cost = 120.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg_rocket_standard")
    ),

    ShopItem(
      id = "mortar_shell",
      category = ShopCategory.AMMUNITION,
      cost = 50.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell")
    ),

    ShopItem(
      id = "mortar_shell_wp",
      category = ShopCategory.AMMUNITION,
      cost = 70.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell_wp")
    ),

    ShopItem(
      id = "mortar_shell_smoke",
      category = ShopCategory.AMMUNITION,
      cost = 20.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell_smoke")
    ),

    ShopItem(
      id = "m2",
      category = ShopCategory.DEPLOYABLE,
      cost = 2000.0,
      uses = setOf("heavy_ammo"),
      teams = setOf(TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("fcp", "empl_m2")
    ),

    ShopItem(
      id = "dshk",
      category = ShopCategory.DEPLOYABLE,
      cost = 2000.0,
      uses = setOf("heavy_ammo"),
      teams = setOf(TeamSide.OFFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("fcp", "empl_dshk")
    ),

    ShopItem(
      id = "mg3",
      category = ShopCategory.DEPLOYABLE,
      cost = 3000.0,
      uses = setOf("rifle_ammo_box"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("fcp", "empl_mg3")
    ),

    ShopItem(
      id = "mortar",
      category = ShopCategory.DEPLOYABLE,
      cost = 500.0,
      uses = setOf("mortar_shell","mortar_shell_wp","mortar_shell_smoke"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_deployer")
    ),

    ShopItem(
      id = "type63",
      category = ShopCategory.DEPLOYABLE,
      cost = 5000.0,
      uses = setOf("medium_rocket_ap","medium_rocket_he","medium_rocket_cm"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "type_63")
    ),

    ShopItem(
      id = "tow",
      category = ShopCategory.DEPLOYABLE,
      cost = 8000.0,
      uses = setOf("medium_anti_ground_missile"),
      teams = setOf(TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "tow")
    ),

    ShopItem(
      id = "kornet",
      category = ShopCategory.DEPLOYABLE,
      cost = 8000.0,
      uses = setOf("medium_anti_ground_missile"),
      teams = setOf(TeamSide.OFFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("fcp", "empl_kornet")
    ),

    ShopItem(
      id = "mk19",
      category = ShopCategory.DEPLOYABLE,
      cost = 5000.0,
      uses = setOf("grenade40mm"),
      teams = setOf(TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("fcp", "empl_mk19")
    ),

    ShopItem(
      id = "ags17",
      category = ShopCategory.DEPLOYABLE,
      cost = 5000.0,
      uses = setOf("grenade40mm"),
      teams = setOf(TeamSide.OFFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("fcp", "empl_ags17")
    ),

    ShopItem(
      id = "spg9",
      category = ShopCategory.DEPLOYABLE,
      cost = 4000.0,
      uses = setOf("medium_shell_ap"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("dragonrise_reforge", "spg9")
    ),

    ShopItem(
      id = "stugna_p_launcher",
      category = ShopCategory.DEPLOYABLE,
      cost = 3000.0,
      uses = setOf("medium_anti_ground_missile","stugna_p_control_panel"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("fcp", "stugna_launcher")
    ),

    ShopItem(
      id = "stugna_p_control_panel",
      category = ShopCategory.DEPLOYABLE,
      cost = 9000.0,
      uses = setOf("stugna_p_launcher"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("fcp", "stugna_controller")
    ),

    ShopItem(
      id = "acacia_planks",
      category = ShopCategory.BLOCKS,
      cost = 0.5,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("minecraft", "acacia_planks")
    ),

    ShopItem(
      id = "sandbag",
      category = ShopCategory.BLOCKS,
      cost = 10.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "sandbag")
    ),

    ShopItem(
      id = "netherite_block",
      category = ShopCategory.BLOCKS,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("minecraft", "netherite_block")
    ),

    ShopItem(
      id = "barbed_wire",
      category = ShopCategory.BLOCKS,
      cost = 5.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "barbed_wire")
    ),

    ShopItem(
      id = "dragon_teeth",
      category = ShopCategory.BLOCKS,
      cost = 5.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "dragon_teeth")
    ),

    ShopItem(
      id = "charging_station",
      category = ShopCategory.BLOCKS,
      cost = 1000.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "charging_station")
    ),

    ShopItem(
      id = "armor_plate",
      category = ShopCategory.OTHER,
      cost = 5.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "armor_plate")
    ),

    ShopItem(
      id = "medical_kit",
      category = ShopCategory.OTHER,
      cost = 5.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "medical_kit")
    ),

    ShopItem(
      id = "drone",
      category = ShopCategory.OTHER,
      cost = 500.0,
      uses = setOf("monitor","mortar_shell","rgo_grenade","c4"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "drone")
    ),

    ShopItem(
      id = "monitor",
      category = ShopCategory.OTHER,
      cost = 250.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "monitor")
    ),

    ShopItem(
      id = "defuser",
      category = ShopCategory.OTHER,
      cost = 2.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "defuser")
    ),

    ShopItem(
      id = "battery",
      category = ShopCategory.OTHER,
      cost = 10.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "battery")
    ),

    ShopItem(
      id = "small_battery_pack",
      category = ShopCategory.OTHER,
      cost = 50.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_battery_pack")
    ),

    ShopItem(
      id = "medium_battery_pack",
      category = ShopCategory.OTHER,
      cost = 500.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_battery_pack")
    ),

    ShopItem(
      id = "large_battery_pack",
      category = ShopCategory.OTHER,
      cost = 2000.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_battery_pack")
    ),

    ShopItem(
      id = "towline",
      category = ShopCategory.OTHER,
      cost = 2.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "towline")
    ),

    ShopItem(
      id = "grenade",
      category = ShopCategory.OTHER,
      cost = 10.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "hand_grenade")
    ),

    ShopItem(
      id = "rgo_grenade",
      category = ShopCategory.OTHER,
      cost = 20.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "rgo_grenade")
    ),

    ShopItem(
      id = "smoke_grenade",
      category = ShopCategory.OTHER,
      cost = 7.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "m18_smoke_grenade")
    ),

    ShopItem(
      id = "claymore",
      category = ShopCategory.OTHER,
      cost = 100.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "claymore_mine")
    ),

    ShopItem(
      id = "blu43b",
      category = ShopCategory.OTHER,
      cost = 200.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "blu_43_mine")
    ),

    ShopItem(
      id = "tm62",
      category = ShopCategory.OTHER,
      cost = 500.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "tm_62")
    ),

    ShopItem(
      id = "ptkm1r",
      category = ShopCategory.OTHER,
      cost = 500.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "ptkm_1r")
    ),

    ShopItem(
      id = "c4",
      category = ShopCategory.OTHER,
      cost = 1000.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "c4_bomb")
    ),

    ShopItem(
      id = "detonator",
      category = ShopCategory.OTHER,
      cost = 2.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = false,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "detonator")
    ),

    ShopItem(
      id = "sodayo",
      category = ShopCategory.VEHICLES,
      cost = 2000.0,
      uses = emptySet(),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "sodayo_pick_up")
    ),

    ShopItem(
      id = "lav150",
      category = ShopCategory.VEHICLES,
      cost = 20000.0,
      uses = setOf("small_shell_ap","small_shell_he","small_shell_gs","rifle_ammo_box","vehicle_smoke"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "lav_150")
    ),

    ShopItem(
      id = "bradley",
      category = ShopCategory.VEHICLES,
      cost = 60000.0,
      uses = setOf("small_shell_ap","small_shell_he","small_shell_gs","rifle_ammo_box","medium_anti_ground_missile","vehicle_smoke"),
      teams = setOf(TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "bradley")
    ),

    ShopItem(
      id = "bmp2",
      category = ShopCategory.VEHICLES,
      cost = 60000.0,
      uses = setOf("small_shell_ap","small_shell_he","small_shell_gs","rifle_ammo_box","medium_anti_ground_missile","vehicle_smoke"),
      teams = setOf(TeamSide.OFFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "bmp_2")
    ),

    ShopItem(
      id = "abrams",
      category = ShopCategory.VEHICLES,
      cost = 150000.0,
      uses = setOf("large_shell_ap","large_shell_he","large_shell_cm","rifle_ammo_box","heavy_ammo","vehicle_smoke"),
      teams = setOf(TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_1a_2")
    ),

    ShopItem(
      id = "t90a",
      category = ShopCategory.VEHICLES,
      cost = 150000.0,
      uses = setOf("large_shell_ap","large_shell_he","large_shell_cm","rifle_ammo_box","heavy_ammo","vehicle_smoke"),
      teams = setOf(TeamSide.OFFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "t_90a")
    ),

    ShopItem(
      id = "archer",
      category = ShopCategory.VEHICLES,
      cost = 200000.0,
      uses = setOf("large_shell_ap","large_shell_he","large_shell_gs","large_shell_wp","heavy_ammo"),
      teams = setOf(TeamSide.OFFENSE,TeamSide.DEFENSE),
      iconIsEntity = true,
      iconItemOrEntityId = ResourceLocation.fromNamespaceAndPath("superbwarfare", "fh_77bw")
    ),

    //
    // GENERATED END
    //
  )

  private val itemsById = items.associateBy { it.id }

  fun getAll(): Iterable<ShopItem> = items
  fun get(id: String): ShopItem? = itemsById[id]
}
