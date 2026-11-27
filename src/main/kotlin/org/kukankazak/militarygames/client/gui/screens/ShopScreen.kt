package org.kukankazak.militarygames.client.gui.screens

import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.EditBox
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component
import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.common.shop.ShopCategory
import org.kukankazak.militarygames.common.shop.ShopCatalog
import org.kukankazak.militarygames.common.shop.ShopItem
import org.kukankazak.militarygames.network.NetworkController
import java.util.stream.Stream

class ShopScreen(
  private val teamSide: TeamSide
) : Screen(Component.literal("Military Shop")) {
  private var activeCategory = ShopCategory.WEAPONS
  private var selectedItem: ShopItem? = null
  private var page = 0

  private lateinit var quantityInput: EditBox

  private val panelWidth = 300
  private val panelHeight = 190

  private val columns = 4
  private val rows = 3
  private val pageSize = columns * rows

  private var panelX = 0
  private var panelY = 0

  override fun isPauseScreen(): Boolean = false

  override fun init() {
    panelX = (width - panelWidth) / 2
    panelY = (height - panelHeight) / 2

    val tabWidth = panelWidth / ShopCategory.entries.size

    ShopCategory.entries.forEachIndexed { index, tab ->
      addRenderableWidget(
        Button.builder(Component.translatable(tab.translationKey)) {
          activeCategory = tab
          page = 0
          selectedItem = null
          rebuildWidgets()
        }
          .bounds(
            panelX + index * tabWidth,
            panelY,
            tabWidth - 2,
            20
          )
          .build()
      )
    }

    quantityInput = EditBox(
      font,
      panelX + 205,
      panelY + 147,
      40,
      18,
      Component.literal("Quantity")
    )

    quantityInput.value = "1"
    quantityInput.setFilter { it.matches(Regex("\\d{0,3}")) }

    addRenderableWidget(quantityInput)

    addRenderableWidget(
      Button.builder(Component.literal("Buy")) {
        val item = selectedItem ?: return@builder

        val quantity = quantityInput.value.toIntOrNull() ?: 0

        if (quantity !in 1..64) return@builder

        NetworkController.sendPurchase(item.id, quantity)
      }
        .bounds(panelX + 250, panelY + 146, 45, 20)
        .build()
    )

    addRenderableWidget(
      Button.builder(Component.literal("<")) {
        if (page > 0) {
          page--
          rebuildWidgets()
        }
      }
        .bounds(panelX + 5, panelY + 166, 25, 20)
        .build()
    )

    addRenderableWidget(
      Button.builder(Component.literal(">")) {
        if ((page + 1) * pageSize < this.getAvailableShopItemsInCategory(activeCategory).count()) {
          page++
          rebuildWidgets()
        }
      }
        .bounds(panelX + 35, panelY + 166, 25, 20)
        .build()
    )

    rebuildGrid()
  }

  private fun getAvailableShopItemsInCategory(category: ShopCategory): Stream<ShopItem> {
    return this.getAvailableShopItems()
      .filter { it.category == category }
  }

  private fun getAvailableShopItems(): Stream<ShopItem> {
    return ShopCatalog.getAll().stream()
      .filter { it.teams.contains(this.teamSide) }
  }

  private fun rebuildGrid() {
    val items = this.getAvailableShopItemsInCategory(activeCategory)
    val start = page * pageSize

    var index = 0
    items.skip(start.toLong()).limit(pageSize.toLong()).forEach { item ->
      val column = index % columns
      val row = index / columns

      val x = panelX + 5 + column * 46
      val y = panelY + 25 + row * 38

      addRenderableWidget(
        Button.builder(
          Component.translatable("militarygames.shop.item." + item.id + ".name")
        ) {
          selectedItem = item
          quantityInput.value = "1"
        }
          .bounds(x, y, 43, 34)
          .build()
      )

      ++index
    }
  }

  override fun rebuildWidgets() {
    clearWidgets()
    init()
  }

  override fun render(
    graphics: GuiGraphics,
    mouseX: Int,
    mouseY: Int,
    partialTick: Float
  ) {
    renderBackground(graphics)

    graphics.fill(
      panelX,
      panelY,
      panelX + panelWidth,
      panelY + panelHeight,
      0xFF202820.toInt()
    )

    graphics.fill(
      panelX + 190,
      panelY + 23,
      panelX + panelWidth - 5,
      panelY + 140,
      0xFF303A30.toInt()
    )

    graphics.drawString(
      font,
      "Military Equipment Shop",
      panelX + 5,
      panelY - 12,
      0xFFFFFF
    )

    val item = selectedItem

    if (item != null) {
      val x = panelX + 195
      var y = panelY + 27

      graphics.drawString(font, Component.translatable("militarygames.shop.item." + item.id + ".name"), x, y, 0xFFFFFF)
      y += 14

      graphics.drawWordWrap(
        font,
        Component.translatable("militarygames.shop.item." + item.id + ".description"),
        x,
        y,
        100,
        0xBBBBBB
      )

      y += 43

      graphics.drawString(
        font,
        "Cost: ${item.cost}",
        x,
        y,
        0xFFFF55
      )

      y += 14
    }
    else {
      graphics.drawString(
        font,
        "Select an item",
        panelX + 205,
        panelY + 70,
        0xAAAAAA
      )
    }

    super.render(graphics, mouseX, mouseY, partialTick)
  }
}