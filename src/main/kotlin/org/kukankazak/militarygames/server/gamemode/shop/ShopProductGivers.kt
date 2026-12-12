package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag
import net.minecraft.resources.ResourceLocation
import org.kukankazak.militarygames.common.shop.ShopIconItem

object ShopProductGivers {
  private val giversMap = mapOf<String, ShopProductGiver>(
    "grach" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mp_443")),
    "glock17" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "glock_17")),
    "colt1911" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_1911")),

    "ak12" to ItemShopProductGiver(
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

    "m4a1" to ItemShopProductGiver(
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

    "m870" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_870"),
      CompoundTag().apply {
        put("Attachments", CompoundTag().apply {
          putInt("Barrel", 0)
          putInt("Grip", 0)
          putInt("Scope", 0)
        })
      }
    ),

    "rpk" to ItemShopProductGiver(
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

    "svd" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "svd"),
      CompoundTag().apply {
        put("Attachments", CompoundTag().apply {
          putInt("Barrel", 0)
          putInt("Scope", 3)
          putInt("Magazine", 0)
        })
      }
    ),

    "rpg7" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg")),

    "pistol_ammo_box" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "handgun_ammo_box")),
    "rifle_ammo_box" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rifle_ammo_box")),
    "shotgun_ammo_box" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "shotgun_ammo_box")),
    "sniper_ammo_box" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "sniper_ammo_box")),
    "heavy_ammo" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "heavy_ammo")),
    "grenade40mm" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "grenade_40mm")),
    "vehicle_smoke" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "vehicle_smoke_ammo")),
    "medium_anti_air_missile" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_anti_air_missile")),
    "medium_anti_ground_missile" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_anti_ground_missile")),
    "small_shell_ap" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_ap")),
    "small_shell_he" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_he")),
    "small_shell_gs" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_gs")),
    "medium_shell_ap" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_shell_ap")),
    "large_shell_ap" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_ap")),
    "large_shell_he" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_he")),
    "large_shell_cm" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_cm")),
    "large_shell_gs" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_gs")),
    "large_shell_wp" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_wp")),
    "medium_rocket_ap" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_ap")),
    "medium_rocket_he" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_he")),
    "medium_rocket_cm" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_cm")),
    "rpg_rocket_yasin_105_tbg" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg_rocket_tbg")),
    "rpg_rocket_pg_7vm" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg_rocket_standard")),
    "mortar_shell" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell")),
    "mortar_shell_wp" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell_wp")),
    "mortar_shell_smoke" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell_smoke")),

    "m2" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_m2")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "dshk" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_dshk")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "mg3" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_mg3")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "mortar" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_deployer")),

    "type63" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "superbwarfare:type_63")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "tow" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "superbwarfare:tow")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "kornet" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_kornet")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "mk19" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_mk19")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "ags17" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:empl_ags17")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "spg9" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("dragonrise_reforge", "spg9")),

    "stugna_p_launcher" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:stugna_launcher")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "stugna_p_control_panel" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "container"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          putString("EntityType", "fcp:stugna_controller")
          putString("id", "superbwarfare:container")
        })
      }
    ),

    "flag_ru" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("minecraft", "blue_banner"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          put("Patterns", ListTag().apply {
            add(CompoundTag().apply {
              putString("Pattern", "ts")
              putInt("Color", 0)
            })
            add(CompoundTag().apply {
              putString("Pattern", "bs")
              putInt("Color", 14)
            })
          })

          put("display", CompoundTag().apply {
            putString("Name", "{\"text\":\"Флаг России\",\"italic\":false}")
          })

          putInt("HideFlags", 32)
        })
      }
    ),

    "flag_ua" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("minecraft", "yellow_banner"),
      CompoundTag().apply {
        put("BlockEntityTag", CompoundTag().apply {
          put("Patterns", ListTag().apply {
            add(CompoundTag().apply {
              putString("Pattern", "hh")
              putInt("Color", 11)
            })
          })

          put("display", CompoundTag().apply {
            putString("Name", "{\"text\":\"Флаг Украины\",\"italic\":false}")
          })

          putInt("HideFlags", 32)
        })
      }
    ),

    "scaffolding" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("minecraft", "scaffolding")),
    "acacia_planks" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("minecraft", "acacia_planks")),
    "sandbag" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "sandbag")),
    "netherite_block" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("minecraft", "netherite_block")),
    "barbed_wire" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "barbed_wire")),
    "dragon_teeth" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "dragon_teeth")),
    "charging_station" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "charging_station")),
    "armor_plate" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "armor_plate")),
    "medical_kit" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medical_kit")),
    "drone" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "drone")),
    "monitor" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "monitor")),
    "defuser" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "defuser")),
    "battery" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "battery")),
    "small_battery_pack" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_battery_pack")),
    "medium_battery_pack" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_battery_pack")),
    "large_battery_pack" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_battery_pack")),
    "towline" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "towline")),
    "grenade" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "hand_grenade")),
    "rgo_grenade" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rgo_grenade")),
    "smoke_grenade" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "m18_smoke_grenade")),
    "claymore" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "claymore_mine")),
    "blu43b" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "blu_43_mine")),
    "tm62" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "tm_62")),
    "ptkm1r" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "ptkm_1r")),

    "c4" to ItemShopProductGiver(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "c4_bomb"),
      CompoundTag().apply {
        putByte("Control", 1)
      }
    ),

    "detonator" to ItemShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "detonator")),

    "sodayo" to VehicleShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "sodayo_pick_up")),
    "lav150" to VehicleShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "lav_150")),
    "bradley" to VehicleShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "bradley")),
    "bmp2" to VehicleShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "bmp_2")),
    "abrams" to VehicleShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_1a_2")),
    "t90a" to VehicleShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "t_90a")),
    "archer" to VehicleShopProductGiver(ResourceLocation.fromNamespaceAndPath("superbwarfare", "fh_77bw")),
  )

  fun getGiverByItemId(id: String): ShopProductGiver? {
    return giversMap[id]
  }
}