package org.kukankazak.militarygames.client.gui

import com.mojang.blaze3d.platform.Lighting
import com.mojang.blaze3d.systems.RenderSystem
import com.mojang.math.Axis
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.renderer.LightTexture
import net.minecraft.world.entity.Entity
import net.minecraft.world.item.ItemStack

fun graphicsTranslateAndScale(graphics: GuiGraphics, x: Int, y: Int, scale: Double, body: () -> Unit) {
  val pose = graphics.pose()
  pose.pushPose()
  try {
    pose.translate(x.toDouble(), y.toDouble(), 0.0)
    pose.scale(scale.toFloat(), scale.toFloat(), 1f)
    body()
  }
  finally {
    pose.popPose()
  }
}

fun renderItemScaled(graphics: GuiGraphics, stack: ItemStack, x: Int, y: Int, scale: Double) {
  val pose = graphics.pose()
  pose.pushPose()
  try {
    pose.translate(x.toDouble(), y.toDouble(), 0.0)
    pose.scale(scale.toFloat(), scale.toFloat(), 1f)
    graphics.renderFakeItem(stack, 0, 0)
  }
  finally {
    pose.popPose()
  }
}

fun renderEntityPreview(
  graphics: GuiGraphics,
  entity: Entity,
  x: Int,
  y: Int,
  size: Int,
  partialTick: Float,
  yaw: Float = 25f,
  scaleMultiplier: Float = 1f
) {
  val mc = Minecraft.getInstance()
  val dispatcher = mc.entityRenderDispatcher
  val pose = graphics.pose()

  // Approximate model dimensions using the entity's bounding box.
  val maxDimension = maxOf(
    entity.bbWidth,
    entity.bbHeight
  ).coerceAtLeast(0.01f)

  // Scale the entity to fit into the preview square.
  val scale = (size * 0.72f / maxDimension) * scaleMultiplier
  val renderedHeight = entity.bbHeight * scale

  // Make sure previously queued GUI elements are rendered first.
  graphics.flush()

  pose.pushPose()

  try {
    // Position the entity in the center of the preview.
    pose.translate(
      (x + size / 2f).toDouble(),
      (y + (size + renderedHeight) / 2f).toDouble(),
      100.0
    )

    pose.mulPose(Axis.ZP.rotationDegrees(180f))
    pose.mulPose(Axis.YP.rotationDegrees(yaw))
    pose.mulPose(Axis.XP.rotationDegrees(1f))

    // Scale the 3D model.
    pose.scale(scale, scale, -scale)

    Lighting.setupForEntityInInventory()

    dispatcher.setRenderShadow(false)
    RenderSystem.enableBlend()

    RenderSystem.runAsFancy {
      dispatcher.render(
        entity,
        0.0,
        0.0,
        0.0,
        0f,
        partialTick,
        pose,
        graphics.bufferSource(),
        LightTexture.FULL_BRIGHT
      )
    }

    // Flush entity geometry before drawing subsequent GUI elements.
    graphics.flush()
  }
  finally {
    dispatcher.setRenderShadow(true)
    Lighting.setupFor3DItems()

    pose.popPose()
  }
}
