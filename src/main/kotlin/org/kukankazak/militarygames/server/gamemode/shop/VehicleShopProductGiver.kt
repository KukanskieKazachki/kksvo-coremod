package org.kukankazak.militarygames.server.gamemode.shop

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraftforge.registries.ForgeRegistries
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.network.packets.s2c.ShopPurchaseResponseS2CPacket
import org.kukankazak.militarygames.server.gamemode.KKGame
import org.kukankazak.militarygames.server.gamemode.KKTeam
import kotlin.math.pow

class VehicleShopProductGiver(
  private val vehicleId: ResourceLocation
) : ShopProductGiver {
  override fun isGivenToInventory(): Boolean = false
  override fun canBeBoughtInBulk(): Boolean = false

  override fun giveToPlayer(
    player: ServerPlayer,
    game: KKGame,
    playersTeam: KKTeam,
    quantity: Int
  ): ShopPurchaseResponseS2CPacket {
    val entityType = ForgeRegistries.ENTITY_TYPES.getValue(this.vehicleId)
      ?: return ShopPurchaseResponseS2CPacket(
        false,
        Component.translatable("militarygames.shop.purchase_response.failure.invalid_mc_entity_id")
          .withStyle(ChatFormatting.RED)
      )

    val vehicleSpawnPos = playersTeam.vehiclesSpawnPos
    val vehicleSpawnYaw = playersTeam.vehiclesSpawnYaw
    val vehicleSpawnZone = playersTeam.vehiclesSpawnZone

    val server = game.getServer()
    val level = server.overworld()

    val checkedVehicleSpawnRadius = 30.0

    for (entity in level.allEntities) {
      if (entity.distanceToSqr(vehicleSpawnPos.x, vehicleSpawnPos.y, vehicleSpawnPos.z) > checkedVehicleSpawnRadius.pow(2))
        continue

      if (
        vehicleSpawnZone.isPointInZone(entity.x, entity.y, entity.z) ||
        // Horrifying solution but works n idc enough
        vehicleSpawnZone.isPointInZone(entity.boundingBox.minX, entity.boundingBox.minY, entity.boundingBox.minZ) ||
        vehicleSpawnZone.isPointInZone(entity.boundingBox.minX, entity.boundingBox.minY, entity.boundingBox.maxZ) ||
        vehicleSpawnZone.isPointInZone(entity.boundingBox.minX, entity.boundingBox.maxY, entity.boundingBox.minZ) ||
        vehicleSpawnZone.isPointInZone(entity.boundingBox.minX, entity.boundingBox.maxY, entity.boundingBox.maxZ) ||
        vehicleSpawnZone.isPointInZone(entity.boundingBox.maxX, entity.boundingBox.minY, entity.boundingBox.minZ) ||
        vehicleSpawnZone.isPointInZone(entity.boundingBox.maxX, entity.boundingBox.minY, entity.boundingBox.maxZ) ||
        vehicleSpawnZone.isPointInZone(entity.boundingBox.maxX, entity.boundingBox.maxY, entity.boundingBox.minZ) ||
        vehicleSpawnZone.isPointInZone(entity.boundingBox.maxX, entity.boundingBox.maxY, entity.boundingBox.maxZ)
      ) {
        return ShopPurchaseResponseS2CPacket(
          false,
          Component.translatable("militarygames.shop.purchase_response.failure.no_vehicle_space")
            .withStyle(ChatFormatting.RED)
        )
      }
    }

    val entity = entityType.create(level)
      ?: return ShopPurchaseResponseS2CPacket(
        false,
        Component.literal("Failed to create an entity")
          .withStyle(ChatFormatting.RED)
      )

    entity.moveTo(vehicleSpawnPos.x, vehicleSpawnPos.y, vehicleSpawnPos.z, vehicleSpawnYaw, 0.0f)
    entity.addTag(TheMod.MOD_ID + ":purchased_vehicle")

    val success = level.addFreshEntity(entity)

    if (!success) {
      return ShopPurchaseResponseS2CPacket(
        false,
        Component.literal("Failed to add an entity to the level")
          .withStyle(ChatFormatting.RED)
      )
    }

    return ShopPurchaseResponseS2CPacket(
      true,
      Component.translatable("militarygames.shop.purchase_response.success.vehicle.single")
        .withStyle(ChatFormatting.GREEN)
    )
  }
}