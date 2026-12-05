package org.kukankazak.militarygames.common.shop

import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag
import net.minecraft.resources.ResourceLocation

object ShopIcons {
  private val nullIcon = ShopIconNull()

  private val iconsMap = mapOf<String, ShopIcon>(
    "grach" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mp_443")),
    "glock17" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "glock_17")),
    "colt1911" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_1911")),
    "ak12" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "ak_12")),
    "m4a1" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_4")),
    "m870" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_870")),
    "rpk" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpk")),
    "svd" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "svd")),
    "rpg7" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg")),
    "pistol_ammo_box" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "handgun_ammo_box")),
    "rifle_ammo_box" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rifle_ammo_box")),
    "shotgun_ammo_box" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "shotgun_ammo_box")),
    "sniper_ammo_box" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "sniper_ammo_box")),
    "heavy_ammo" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "heavy_ammo")),
    "grenade40mm" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "grenade_40mm")),
    "vehicle_smoke" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "vehicle_smoke_ammo")),
    "medium_anti_air_missile" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_anti_air_missile")),
    "medium_anti_ground_missile" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_anti_ground_missile")),
    "small_shell_ap" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_ap")),
    "small_shell_he" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_he")),
    "small_shell_gs" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_shell_gs")),
    "medium_shell_ap" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_shell_ap")),
    "large_shell_ap" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_ap")),
    "large_shell_he" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_he")),
    "large_shell_cm" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_cm")),
    "large_shell_gs" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_gs")),
    "large_shell_wp" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_shell_wp")),
    "medium_rocket_ap" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_ap")),
    "medium_rocket_he" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_he")),
    "medium_rocket_cm" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_rocket_cm")),
    "rpg_rocket_yasin_105_tbg" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg_rocket_tbg")),
    "rpg_rocket_pg_7vm" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rpg_rocket_standard")),
    "mortar_shell" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell")),
    "mortar_shell_wp" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell_wp")),
    "mortar_shell_smoke" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_shell_smoke")),

    "m2" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("fcp", "empl_m2"),
    ) {
      EntityDrawingParameters(
        translateX = 20.0,
        translateY = 26.0,
        translateZ = 100.0,
        scaleX = 20.0f,
        scaleY = 20.0f,
        scaleZ = 20.0f,
        pitch = 0.0f,
        yaw = -25.0f,
      )
    },

    "dshk" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("fcp", "empl_dshk"),
    ) {
      EntityDrawingParameters(
        translateX = 23.0,
        translateY = 31.0,
        translateZ = 100.0,
        scaleX = 15.0f,
        scaleY = 15.0f,
        scaleZ = 15.0f,
        pitch = 0.0f,
        yaw = -35.0f,
      )
    },

    "mg3" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("fcp", "empl_mg3"),
    ) {
      EntityDrawingParameters(
        translateX = 20.0,
        translateY = 26.0,
        translateZ = 100.0,
        scaleX = 20.0f,
        scaleY = 20.0f,
        scaleZ = 20.0f,
        pitch = 0.0f,
        yaw = -40.0f,
      )
    },

    "mortar" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "mortar_deployer")),

    "type63" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "type_63"),
    ) {
      EntityDrawingParameters(
        translateX = 21.5,
        translateY = 29.0,
        translateZ = 100.0,
        scaleX = 15.0f,
        scaleY = 15.0f,
        scaleZ = 15.0f,
        pitch = 0.0f,
        yaw = -8.0f,
      )
    },

    "tow" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "tow"),
    ) {
      EntityDrawingParameters(
        translateX = 21.5,
        translateY = 29.0,
        translateZ = 100.0,
        scaleX = 16.0f,
        scaleY = 16.0f,
        scaleZ = 16.0f,
        pitch = 0.0f,
        yaw = -35.0f,
      )
    },

    "kornet" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("fcp", "empl_kornet"),
    ) {
      EntityDrawingParameters(
        translateX = 19.0,
        translateY = 30.0,
        translateZ = 100.0,
        scaleX = 16.0f,
        scaleY = 16.0f,
        scaleZ = 16.0f,
        pitch = 10.0f,
        yaw = -50.0f,
      )
    },

    "mk19" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("fcp", "empl_mk19"),
    ) {
      EntityDrawingParameters(
        translateX = 20.5,
        translateY = 25.5,
        translateZ = 100.0,
        scaleX = 16.0f,
        scaleY = 16.0f,
        scaleZ = 16.0f,
        pitch = 0.0f,
        yaw = -65.0f,
      )
    },

    "ags17" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("fcp", "empl_ags17"),
    ) {
      EntityDrawingParameters(
        translateX = 20.5,
        translateY = 25.5,
        translateZ = 100.0,
        scaleX = 16.0f,
        scaleY = 16.0f,
        scaleZ = 16.0f,
        pitch = 0.0f,
        yaw = -65.0f,
      )
    },

    "spg9" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("dragonrise_reforge", "spg9")),

    "stugna_p_launcher" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("fcp", "stugna_launcher"),
    ) {
      EntityDrawingParameters(
        translateX = 21.5,
        translateY = 28.0,
        translateZ = 100.0,
        scaleX = 16.0f,
        scaleY = 16.0f,
        scaleZ = 16.0f,
        pitch = 0.0f,
        yaw = -45.0f,
      )
    },

    "stugna_p_control_panel" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("fcp", "stugna_controller"),
    ) {
      EntityDrawingParameters(
        translateX = 21.5,
        translateY = 26.0,
        translateZ = 100.0,
        scaleX = 23.0f,
        scaleY = 23.0f,
        scaleZ = 23.0f,
        pitch = -15.0f,
        yaw = -195.0f,
      )
    },

    "flag_ru" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("minecraft", "blue_banner"),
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
      }),

    "flag_ua" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("minecraft", "yellow_banner"),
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
      }),

    "scaffolding" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("minecraft", "scaffolding")),
    "acacia_planks" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("minecraft", "acacia_planks")),
    "sandbag" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "sandbag")),
    "netherite_block" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("minecraft", "netherite_block")),
    "barbed_wire" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "barbed_wire")),
    "dragon_teeth" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "dragon_teeth")),
    "charging_station" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "charging_station")),
    "armor_plate" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "armor_plate")),
    "medical_kit" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medical_kit")),
    "drone" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "drone")),
    "monitor" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "monitor")),
    "defuser" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "defuser")),
    "battery" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "battery")),
    "small_battery_pack" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "small_battery_pack")),
    "medium_battery_pack" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "medium_battery_pack")),
    "large_battery_pack" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "large_battery_pack")),
    "towline" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "towline")),
    "grenade" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "hand_grenade")),
    "rgo_grenade" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "rgo_grenade")),
    "smoke_grenade" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "m18_smoke_grenade")),
    "claymore" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "claymore_mine")),
    "blu43b" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "blu_43_mine")),
    "tm62" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "tm_62")),
    "ptkm1r" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "ptkm_1r")),
    "c4" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "c4_bomb")),
    "detonator" to ShopIconItem(ResourceLocation.fromNamespaceAndPath("superbwarfare", "detonator")),

    "sodayo" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "sodayo_pick_up"),
    ) {
      EntityDrawingParameters(
        translateX = 23.0,
        translateY = 27.0,
        translateZ = 100.0,
        scaleX = 8.0f,
        scaleY = 8.0f,
        scaleZ = 8.0f,
        pitch = 15f,
        yaw = 15.0f,
      )
    },

    "lav150" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "lav_150"),
    ) {
      EntityDrawingParameters(
        translateX = 21.0,
        translateY = 30.0,
        translateZ = 100.0,
        scaleX = 8.0f,
        scaleY = 8.0f,
        scaleZ = 8.0f,
        pitch = 15f,
        yaw = 15.0f,
      )
    },

    "bradley" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "bradley"),
    ) {
      EntityDrawingParameters(
        translateX = 22.0,
        translateY = 27.0,
        translateZ = 100.0,
        scaleX = 5.5f,
        scaleY = 5.5f,
        scaleZ = 5.5f,
        pitch = 15f,
        yaw = 15.0f,
      )
    },

    "bmp2" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "bmp_2"),
    ) {
      EntityDrawingParameters(
        translateX = 23.0,
        translateY = 26.0,
        translateZ = 100.0,
        scaleX = 5.5f,
        scaleY = 5.5f,
        scaleZ = 5.5f,
        pitch = 15f,
        yaw = 15.0f,
      )
    },

    "abrams" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "m_1a_2"),
    ) {
      EntityDrawingParameters(
        translateX = 21.0,
        translateY = 27.0,
        translateZ = 100.0,
        scaleX = 5.0f,
        scaleY = 5.0f,
        scaleZ = 5.0f,
        pitch = 15f,
        yaw = 15.0f,
      )
    },

    "t90a" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "t_90a"),
    ) {
      EntityDrawingParameters(
        translateX = 21.0,
        translateY = 24.0,
        translateZ = 100.0,
        scaleX = 5.0f,
        scaleY = 5.0f,
        scaleZ = 5.0f,
        pitch = 15f,
        yaw = 15.0f,
      )
    },

    "archer" to ShopIconEntity(
      ResourceLocation.fromNamespaceAndPath("superbwarfare", "fh_77bw"),
    ) {
      EntityDrawingParameters(
        translateX = 21.0,
        translateY = 30.0,
        translateZ = 100.0,
        scaleX = 4.0f,
        scaleY = 4.0f,
        scaleZ = 4.0f,
        pitch = 10.0f,
        yaw = 15.0f,
      )
    },
  )

  fun getIconByItemId(id: String): ShopIcon {
    return iconsMap[id] ?: nullIcon
  }
}
