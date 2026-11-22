package org.kukankazak.militarygames.network

import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraftforge.network.NetworkDirection
import net.minecraftforge.network.NetworkRegistry
import net.minecraftforge.network.PacketDistributor
import net.minecraftforge.network.simple.SimpleChannel
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.network.packets.HudSyncS2CPacket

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
}
