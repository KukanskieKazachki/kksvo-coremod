package org.kukankazak.militarygames.network

import net.minecraft.client.Minecraft
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn
import net.minecraftforge.network.NetworkDirection
import net.minecraftforge.network.NetworkRegistry
import net.minecraftforge.network.PacketDistributor
import net.minecraftforge.network.simple.SimpleChannel
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.client.gui.screens.ShopScreen
import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.network.packets.c2s.ShopPurchaseC2SPacket
import org.kukankazak.militarygames.network.packets.s2c.HudSyncS2CPacket
import org.kukankazak.militarygames.network.packets.s2c.ShopOpenS2CPacket

object NetworkController {
  private const val PROTOCOL_VERSION = "1"

  private val CHANNEL: SimpleChannel = NetworkRegistry.newSimpleChannel(
    ResourceLocation.fromNamespaceAndPath(TheMod.MOD_ID, "main"),
    { PROTOCOL_VERSION },
    { it == PROTOCOL_VERSION },
    { it == PROTOCOL_VERSION }
  )

  fun register() {
    CHANNEL.messageBuilder(
      ShopPurchaseC2SPacket::class.java,
      10,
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
        val player = context.get().sender

        if (player != null) {
//          ShopService.purchase(
//            player,
//            packet.itemId,
//            packet.quantity
//          )
        }
      }
      .add()

    CHANNEL.messageBuilder(
      ShopOpenS2CPacket::class.java,
      11,
      NetworkDirection.PLAY_TO_CLIENT
    )
      .encoder { packet, buffer ->
        buffer.writeVarInt(packet.teamSide.ordinal)
      }
      .decoder { buffer ->
        ShopOpenS2CPacket(
          TeamSide.entries[buffer.readVarInt()]
        )
      }
      .consumerMainThread { packet, _ ->
        unsafeRunWhenOn(Dist.CLIENT) {
          Runnable {
            packet.handle()
          }
        }
      }
      .add()

    CHANNEL.messageBuilder(
      HudSyncS2CPacket::class.java,
      0,
      NetworkDirection.PLAY_TO_CLIENT
    )
      .encoder { packet, buffer ->
        buffer.writeBoolean(packet.isOnCapturePoint)
      }
      .decoder { buffer ->
        HudSyncS2CPacket(
          isOnCapturePoint = buffer.readBoolean()
        )
      }
      .consumerMainThread { packet, _ ->
        HudSyncState.update(packet.isOnCapturePoint)
      }
      .add()
  }

  fun sendHudData(
    player: ServerPlayer,
    isOnCapturePoint: Boolean
  ) {
    CHANNEL.send(
      PacketDistributor.PLAYER.with { player },
      HudSyncS2CPacket(isOnCapturePoint)
    )
  }

  fun openShop(player: ServerPlayer, teamSide: TeamSide) {
    CHANNEL.send(
      PacketDistributor.PLAYER.with { player },
      ShopOpenS2CPacket(teamSide)
    )
  }

  fun sendPurchase(itemId: String, quantity: Int) {
    CHANNEL.sendToServer(
      ShopPurchaseC2SPacket(itemId, quantity)
    )
  }
}
