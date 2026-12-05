package org.kukankazak.militarygames.common.shop

import net.minecraft.client.gui.GuiGraphics

interface ShopIcon {
  fun prepare()
  fun free()
  fun render(graphics: GuiGraphics, left: Int, top: Int, partialTick: Float)
}
