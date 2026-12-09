@file:OptIn(ExperimentalTime::class)

package org.kukankazak.militarygames.network

import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn
import net.minecraftforge.network.NetworkDirection
import net.minecraftforge.network.NetworkRegistry
import net.minecraftforge.network.PacketDistributor
import net.minecraftforge.network.simple.SimpleChannel
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.network.packets.c2s.ShopPurchaseC2SPacket
import org.kukankazak.militarygames.network.packets.s2c.*
import kotlin.time.ExperimentalTime
import kotlin.time.toJavaInstant
import kotlin.time.toKotlinInstant

object NetworkController {
  private const val PROTOCOL_VERSION = "1"

  private val CHANNEL: SimpleChannel = NetworkRegistry.newSimpleChannel(
    ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "main"),
    { PROTOCOL_VERSION },
    { it == PROTOCOL_VERSION },
    { it == PROTOCOL_VERSION }
  )

  private const val SHOP_PURCHASE_C2S_PACKET_ID = 0

  private const val SHOP_OPEN_S2C_PACKET_ID = 1
  private const val SYNC_PLAYER_DATA_S2C_PACKET_ID = 3
  private const val SYNC_TEAM_DATA_S2C_PACKET_ID = 5
  private const val SHOP_SET_ERROR_STRING_S2C_PACKET_ID = 7
  private const val SYNC_GAME_DATA_S2C_PACKET_ID = 9

  fun register() {
    CHANNEL.messageBuilder(
      ShopPurchaseC2SPacket::class.java,
      SHOP_PURCHASE_C2S_PACKET_ID,
      NetworkDirection.PLAY_TO_SERVER
    )
      .encoder { packet, buffer ->
        buffer.writeUtf(packet.itemId, 64)
        buffer.writeVarInt(packet.quantity)
      }
      .decoder { buffer ->
        ShopPurchaseC2SPacket(
          itemId = buffer.readUtf(64),
          quantity = buffer.readVarInt()
        )
      }
      .consumerMainThread { packet, context ->
        val player = context.get().sender ?: return@consumerMainThread
        packet.handleOnServer(player)
      }
      .add()

    CHANNEL.messageBuilder(
      ShopOpenS2CPacket::class.java,
      SHOP_OPEN_S2C_PACKET_ID,
      NetworkDirection.PLAY_TO_CLIENT
    )
      .encoder { packet, buffer ->
        buffer.writeVarInt(packet.teamSide.ordinal)
      }
      .decoder { buffer ->
        ShopOpenS2CPacket(
          teamSide = TeamSide.entries[buffer.readVarInt()]
        )
      }
      .consumerMainThread { packet, _ ->
        unsafeRunWhenOn(Dist.CLIENT) { Runnable { packet.handleOnClient() } }
      }
      .add()

    CHANNEL.messageBuilder(
      ShopPurchaseResponseS2CPacket::class.java,
      SHOP_SET_ERROR_STRING_S2C_PACKET_ID,
      NetworkDirection.PLAY_TO_CLIENT
    )
      .encoder { packet, buffer ->
        buffer.writeBoolean(packet.isSuccess)
        buffer.writeComponent(packet.infoString)
      }
      .decoder { buffer ->
        ShopPurchaseResponseS2CPacket(
          buffer.readBoolean(),
          buffer.readComponent()
        )
      }
      .consumerMainThread { packet, _ ->
        unsafeRunWhenOn(Dist.CLIENT) { Runnable { packet.handleOnClient() } }
      }
      .add()

    CHANNEL.messageBuilder(
      SyncPlayerDataS2CPacket::class.java,
      SYNC_PLAYER_DATA_S2C_PACKET_ID,
      NetworkDirection.PLAY_TO_CLIENT
    )
      .encoder { packet, buffer ->
        buffer.writeBoolean(packet.isOnCapturePoint)
        buffer.writeBoolean(packet.isCanUseShop)
      }
      .decoder { buffer ->
        SyncPlayerDataS2CPacket(
          isOnCapturePoint = buffer.readBoolean(),
          isCanUseShop = buffer.readBoolean()
        )
      }
      .consumerMainThread { packet, _ ->
        unsafeRunWhenOn(Dist.CLIENT) { Runnable { packet.handleOnClient() } }
      }
      .add()

    CHANNEL.messageBuilder(
      SyncTeamDataS2CPacket::class.java,
      SYNC_TEAM_DATA_S2C_PACKET_ID,
      NetworkDirection.PLAY_TO_CLIENT
    )
      .encoder { packet, buffer ->
        buffer.writeVarInt(packet.teamSide.ordinal)
        buffer.writeDouble(packet.balance)
      }
      .decoder { buffer ->
        SyncTeamDataS2CPacket(
          teamSide = TeamSide.entries[buffer.readVarInt()],
          balance = buffer.readDouble()
        )
      }
      .consumerMainThread { packet, _ ->
        unsafeRunWhenOn(Dist.CLIENT) { Runnable { packet.handleOnClient() } }
      }
      .add()

    CHANNEL.messageBuilder(
      SyncGameDataS2CPacket::class.java,
      SYNC_GAME_DATA_S2C_PACKET_ID,
      NetworkDirection.PLAY_TO_CLIENT
    )
      .encoder { packet, buffer ->
        buffer.writeInstant(packet.preparationEndAt.toJavaInstant())
      }
      .decoder { buffer ->
        SyncGameDataS2CPacket(
          preparationEndAt = buffer.readInstant().toKotlinInstant()
        )
      }
      .consumerMainThread { packet, _ ->
        unsafeRunWhenOn(Dist.CLIENT) { Runnable { packet.handleOnClient() } }
      }
      .add()
  }

  fun <T> sendPacketToPlayer(player: ServerPlayer, packet: T) {
    CHANNEL.send(PacketDistributor.PLAYER.with { player }, packet)
  }

  fun <T> sendPacketToServer(packet: T) {
    CHANNEL.sendToServer(packet)
  }
}
