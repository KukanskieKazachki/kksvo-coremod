package org.kukankazak.militarygames.common.shop

import net.minecraft.client.gui.GuiGraphics

class ShopIconNull : ShopIcon {
  override fun prepare() {}
  override fun free() {}
  override fun render(graphics: GuiGraphics, left: Int, top: Int, partialTick: Float) {}
}
