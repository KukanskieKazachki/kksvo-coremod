package org.kukankazak.militarygames.client.gui

import net.minecraft.client.gui.GuiGraphics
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
