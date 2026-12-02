package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.nbt.CompoundTag
import net.minecraft.resources.ResourceLocation

object ShopProductGivers {
  private val giversMap = mapOf<String, ShopProductGiver>(
    "grach" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mp_443")),
    "glock17" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "glock_17")),
    "colt1911" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_1911")),

    "ak12" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "ak_12"),
      CompoundTag().apply {
        put("Attachments", CompoundTag().apply {
          putInt("Barrel", 1)
          putInt("Grip", 2)
          putInt("Scope", 1)
          putInt("Stock", 1)
          putInt("Magazine", 0)
        })
      }
    ),

    "m4a1" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_4"),
      CompoundTag().apply {
        put("Attachments", CompoundTag().apply {
          putInt("Barrel", 1)
          putInt("Grip", 2)
          putInt("Scope", 1)
          putInt("Stock", 1)
          putInt("Magazine", 0)
        })
      }
    ),

    "m870" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_870"),
      CompoundTag().apply {
        put("Attachments", CompoundTag().apply {
          putInt("Barrel", 0)
          putInt("Grip", 0)
          putInt("Scope", 0)
        })
      }
    ),

    "rpk" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpk"),
      CompoundTag().apply {
        put("Attachments", CompoundTag().apply {
          putInt("Barrel", 1)
          putInt("Grip", 1)
          putInt("Scope", 2)
          putInt("Stock", 2)
          putInt("Magazine", 2)
        })
      }
    ),

    "svd" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "svd"),
      CompoundTag().apply {
        put("Attachments", CompoundTag().apply {
          putInt("Barrel", 2)
          putInt("Scope", 3)
          putInt("Magazine", 0)
        })
      }
    ),

    "rpg7" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg")),

    "pistol_ammo_box" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "handgun_ammo_box")),
    "rifle_ammo_box" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rifle_ammo_box")),
    "shotgun_ammo_box" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "shotgun_ammo_box")),
    "sniper_ammo_box" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "sniper_ammo_box")),
    "heavy_ammo" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "heavy_ammo")),
    "grenade40mm" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "grenade_40mm")),
    "vehicle_smoke" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "vehicle_smoke_ammo")),
    "medium_anti_air_missile" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_anti_air_missile")),
    "medium_anti_ground_missile" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_anti_ground_missile")),
    "small_shell_ap" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_ap")),
    "small_shell_he" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_he")),
    "small_shell_gs" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_gs")),
    "medium_shell_ap" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_shell_ap")),
    "large_shell_ap" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_ap")),
    "large_shell_he" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_he")),
    "large_shell_cm" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_cm")),
    "large_shell_gs" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_gs")),
    "large_shell_wp" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_wp")),
    "medium_rocket_ap" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_ap")),
    "medium_rocket_he" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_he")),
    "medium_rocket_cm" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_cm")),
    "rpg_rocket_yasin_105_tbg" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg_rocket_tbg")),
    "rpg_rocket_pg_7vm" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg_rocket_standard")),
    "mortar_shell" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell")),
    "mortar_shell_wp" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell_wp")),
    "mortar_shell_smoke" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell_smoke")),

    "m2" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_m2")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "dshk" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_dshk")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "mg3" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_mg3")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "mortar" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_deployer")),

    "type63" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "superbwarfare:type_63")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "tow" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "superbwarfare:tow")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "kornet" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_kornet")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "mk19" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_mk19")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "ags17" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_ags17")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "spg9" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("dragonrise_reforge", "spg9")),

    "stugna_p_launcher" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:stugna_launcher")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "stugna_p_control_panel" to SimpleItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:stugna_controller")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "acacia_planks" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("minecraft", "acacia_planks")),
    "sandbag" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "sandbag")),
    "netherite_block" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("minecraft", "netherite_block")),
    "barbed_wire" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "barbed_wire")),
    "dragon_teeth" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "dragon_teeth")),
    "charging_station" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "charging_station")),
    "armor_plate" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "armor_plate")),
    "medical_kit" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medical_kit")),
    "drone" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "drone")),
    "monitor" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "monitor")),
    "defuser" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "defuser")),
    "battery" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "battery")),
    "small_battery_pack" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_battery_pack")),
    "medium_battery_pack" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_battery_pack")),
    "large_battery_pack" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_battery_pack")),
    "towline" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "towline")),
    "grenade" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "hand_grenade")),
    "rgo_grenade" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rgo_grenade")),
    "smoke_grenade" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "m18_smoke_grenade")),
    "claymore" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "claymore_mine")),
    "blu43b" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "blu_43_mine")),
    "tm62" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "tm_62")),
    "ptkm1r" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "ptkm_1r")),
    "c4" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "c4_bomb")),
    "detonator" to SimpleItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "detonator")),
  )

  fun getGiverByItemId(id: String): ShopProductGiver? {
    return giversMap[id]
  }
}