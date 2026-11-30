package org.kukankazak.militarygames.client.gui

import net.minecraft.client.gui.Font
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.components.AbstractWidget
import net.minecraft.client.gui.narration.NarrationElementOutput
import net.minecraft.network.chat.Component

object ScrollingTextRenderer {
  private val helper = object : AbstractWidget(0, 0, 1, 1, Component.empty()) {
    override fun renderWidget(
      graphics: GuiGraphics,
      mouseX: Int,
      mouseY: Int,
      partialTick: Float
    ) {}

    override fun updateWidgetNarration(output: NarrationElementOutput) {
      this.defaultButtonNarrationText(output)
    }

    fun draw(
      graphics: GuiGraphics,
      font: Font,
      text: Component,
      left: Int,
      top: Int,
      right: Int,
      bottom: Int,
      color: Int
    ) {
      renderScrollingString(
        graphics,
        font,
        text,
        left,
        top,
        right,
        bottom,
        color
      )
    }
  }

  fun draw(
    graphics: GuiGraphics,
    font: Font,
    text: Component,
    left: Int,
    top: Int,
    right: Int,
    bottom: Int,
    color: Int
  ) {
    helper.draw(
      graphics, font, text,
      left, top, right, bottom, color
    )
  }
}
