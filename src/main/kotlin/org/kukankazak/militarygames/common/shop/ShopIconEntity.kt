package org.kukankazak.militarygames.common.shop

import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.entity.Entity
import net.minecraftforge.registries.ForgeRegistries
import org.kukankazak.militarygames.client.gui.renderEntityPreview

class ShopIconEntity(
  private val entityId: ResourceLocation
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
    renderEntityPreview(
      graphics,
      entity,
      left,
      top,
      48,
      partialTick,
      yaw = 165f
    )
  }
}
