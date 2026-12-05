package org.kukankazak.militarygames.common.shop

import net.minecraft.client.gui.GuiGraphics
import net.minecraft.nbt.CompoundTag
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import net.minecraftforge.registries.ForgeRegistries
import org.kukankazak.militarygames.client.gui.renderItemScaled

class ShopIconItem(
  private val itemId: ResourceLocation,
  private val tag: CompoundTag = CompoundTag()
) : ShopIcon {
  private var itemStack: ItemStack? = null

  override fun prepare() {
    val item = ForgeRegistries.ITEMS.getValue(this.itemId) ?: return

    val stack = ItemStack(item, 1)
    stack.tag = this.tag

    this.itemStack = stack
  }

  override fun free() {
    this.itemStack = null
  }

  override fun render(graphics: GuiGraphics, left: Int, top: Int, partialTick: Float) {
    val itemStack = this.itemStack ?: return
    renderItemScaled(graphics, itemStack, left + 6, top + 5, 1.7)
  }
}
