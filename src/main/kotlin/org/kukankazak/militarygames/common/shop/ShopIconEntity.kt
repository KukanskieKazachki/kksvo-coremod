package org.kukankazak.militarygames.common.shop

import com.mojang.blaze3d.platform.Lighting
import com.mojang.blaze3d.systems.RenderSystem
import com.mojang.math.Axis
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.renderer.LightTexture
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.entity.Entity
import net.minecraftforge.registries.ForgeRegistries

data class EntityDrawingParameters(
  val translateX: Double = 24.0,
  val translateY: Double = 24.0,
  val translateZ: Double = 100.0,
  val scaleX: Float = 1.0f,
  val scaleY: Float = 1.0f,
  val scaleZ: Float = 1.0f,
  val pitch: Float = 1.0f,
  val yaw: Float = 165.0f
)

class ShopIconEntity(
  private val entityId: ResourceLocation,
  private val drawingParametersProvider: () -> EntityDrawingParameters
) : ShopIcon {
  private var entity: Entity? = null

  override fun prepare() {
    val entityType = ForgeRegistries.ENTITY_TYPES.getValue(this.entityId) ?: return

    val mc = Minecraft.getInstance()
    val level = mc.level ?: return

    val entity = entityType.create(level) ?: return
    entity.setPos(0.0, 0.0, 0.0)

    this.entity = entity
  }

  override fun free() {
    this.entity = null
  }

  override fun render(graphics: GuiGraphics, left: Int, top: Int, partialTick: Float) {
    val entity = this.entity ?: return
    val mc = Minecraft.getInstance()
    val dispatcher = mc.entityRenderDispatcher
    val pose = graphics.pose()

    graphics.flush()
    pose.pushPose()

    val params = this.drawingParametersProvider()

    try {
      pose.translate(left + params.translateX, top + params.translateY, params.translateZ)
      pose.mulPose(Axis.ZP.rotationDegrees(180f))
      pose.mulPose(Axis.YP.rotationDegrees(params.yaw))
      pose.mulPose(Axis.XP.rotationDegrees(params.pitch))
      pose.scale(params.scaleX, params.scaleY, params.scaleZ)

      Lighting.setupForEntityInInventory()

      dispatcher.setRenderShadow(false)
      RenderSystem.enableBlend()

      RenderSystem.runAsFancy {
        dispatcher.render(
          entity,
          0.0, 0.0, 0.0, 0f,
          partialTick, pose,
          graphics.bufferSource(),
          LightTexture.FULL_BRIGHT
        )
      }

      graphics.flush()
    }
    finally {
      dispatcher.setRenderShadow(true)
      Lighting.setupFor3DItems()
      pose.popPose()
    }
  }
}
