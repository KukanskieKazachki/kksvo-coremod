package org.kukankazak.militarygames.client.gui.screens

import com.ibm.icu.util.Currency
import net.minecraft.ChatFormatting
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.Font
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.components.AbstractWidget
import net.minecraft.client.gui.components.ObjectSelectionList
import net.minecraft.client.gui.narration.NarrationElementOutput
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import net.minecraftforge.registries.ForgeRegistries
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.client.data.teams.ClientTeamSyncData
import org.kukankazak.militarygames.client.gui.ScrollingTextRenderer
import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.common.shop.ShopCatalog
import org.kukankazak.militarygames.common.shop.ShopCategory
import org.kukankazak.militarygames.common.shop.ShopItem
import java.text.DecimalFormat
import java.util.Locale
import kotlin.math.roundToInt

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

class ShopScreen(
  private val teamSide: TeamSide
) : Screen(Component.literal("Military Shop")) {
  //
  // Constants
  //

  private val screenPaddingX = 100
  private val screenPaddingY = 80

  private val shopPaddingX = 20
  private val shopPaddingY = 20

  private val categoriesCount = ShopCategory.entries.size

  //
  // Rendering variables
  //

  private var shopWidth = 0
  private var shopHeight = 0
  private var shopX = 0
  private var shopY = 0

  private var tabsBeginX = 0
  private var tabsBeginY = 0
  private var tabsTotalWidth = 0
  private var tabWidth = 0
  private var tabHeight = 0

  private var shopCatalogWidth = 0
  private var shopCatalogHeight = 0
  private var shopCatalogListLeft = 0
  private var shopCatalogListTop = 0
  private var shopCatalogListRight = 0
  private var shopCatalogListBottom = 0

  private var shopItemInfoWidth = 0
  private var shopItemInfoHeight = 0
  private var shopItemInfoLeft = 0
  private var shopItemInfoTop = 0
  private var shopItemInfoRight = 0
  private var shopItemInfoBottom = 0

  //
  // State
  //

  private var activeCategory: ShopCategory = ShopCategory.WEAPONS
    set(value) {
      field = value
      this.onActiveCategoryChanged()
    }

  private var activeItem: ShopItem? = null

  // ===============================================================================================

  override fun isPauseScreen(): Boolean = false

  override fun init() {
    this.shopWidth = this.width - (this.screenPaddingX * 2)
    this.shopHeight = this.height - (this.screenPaddingY * 2)

    this.shopX = (this.width / 2) - (this.shopWidth / 2)
    this.shopY = (this.height / 2) - (this.shopHeight / 2)

    this.tabsBeginX = this.shopX + this.shopPaddingX
    this.tabsBeginY = this.shopY + this.shopPaddingY
    this.tabsTotalWidth = (this.shopWidth - (this.shopPaddingX * 2))
    this.tabWidth = this.tabsTotalWidth / this.categoriesCount
    this.tabHeight = 30

    val tabsBottom = this.tabsBeginY + this.tabHeight

    this.shopCatalogWidth = (this.shopWidth * 0.48).toInt()
    this.shopCatalogListLeft = this.shopX + this.shopPaddingX
    this.shopCatalogListTop = tabsBottom + 15
    this.shopCatalogListRight = this.shopCatalogListLeft + this.shopCatalogWidth
    this.shopCatalogListBottom = this.shopY + this.shopHeight - 15
    this.shopCatalogHeight = this.shopCatalogListBottom - this.shopCatalogListTop

    this.shopItemInfoLeft = this.shopCatalogListRight + 10 + 1 + 10
    this.shopItemInfoTop = this.shopCatalogListTop + 5
    this.shopItemInfoRight = this.shopX + this.shopWidth - 20
    this.shopItemInfoBottom = this.shopY + this.shopHeight - 20
    this.shopItemInfoWidth = this.shopItemInfoRight - this.shopItemInfoLeft
    this.shopItemInfoHeight = this.shopItemInfoBottom - this.shopItemInfoTop

    ShopCategory.entries.forEachIndexed { index, category ->
      val tabX = this.tabsBeginX + (this.tabWidth * index)
      val tabY = this.tabsBeginY

      this.addRenderableWidget(
        ShopTabButton(
          tabX, tabY, this.tabWidth, this.tabHeight,
          this.font, category, this
        )
      )
    }

    val shopItemListWidget = ShopCatalogList(
      Minecraft.getInstance(),
      left = this.shopCatalogListLeft,
      top = this.shopCatalogListTop,
      right = this.shopCatalogListRight,
      bottom = this.shopCatalogListBottom,
      itemWidth = this.shopCatalogWidth - 30,
      itemHeight = 40,
      this
    )

    val activeCatalog = this.getAvailableShopItemsInCategory(this.activeCategory)
    shopItemListWidget.setProducts(activeCatalog)

    this.addRenderableWidget(shopItemListWidget)
  }

  private fun getAvailableShopItemsInCategory(category: ShopCategory): Iterable<ShopItem> {
    return ShopCatalog.getAll()
      .filter { it.teams.contains(this.teamSide) && it.category == category }
  }

  private fun getAvailableShopItems(): Iterable<ShopItem> {
    return ShopCatalog.getAll()
      .filter { it.teams.contains(this.teamSide) }
  }

  private fun onActiveCategoryChanged() {
    this.activeItem = null
    this.rebuildWidgets()
  }

  override fun rebuildWidgets() {
    this.clearWidgets()
    this.init()
  }

  override fun render(
    graphics: GuiGraphics,
    mouseX: Int,
    mouseY: Int,
    partialTick: Float
  ) {
    this.renderBackground(graphics)

    val teamBalance = ClientTeamSyncData.balance
    val teamBalanceFormatted = Component.literal(DecimalFormat.getCurrencyInstance(Locale.US).format(teamBalance))
    val teamBalanceFormattedWidth = this.font.width(teamBalanceFormatted)

    val pose = graphics.pose()
    pose.pushPose()
    try {
      val balanceScale = 1.5

      pose.translate(
        this.shopX + this.shopWidth - (teamBalanceFormattedWidth * balanceScale) - 5,
        this.shopY - (font.lineHeight * balanceScale) - 5,
        0.0)
      pose.scale(balanceScale.toFloat(), balanceScale.toFloat(), 1f)
      graphics.drawString(this.font, teamBalanceFormatted, 0, 0, 0xFFC2DA79.toInt())
    }
    finally {
      pose.popPose()
    }

    graphics.fill(
      this.shopX - 1,
      this.shopY - 1,
      this.shopWidth + this.shopX + 1,
      this.shopHeight + this.shopY + 1,
      0xFF46523E.toInt()
    )

    graphics.fill(
      this.shopX,
      this.shopY,
      this.shopWidth + this.shopX,
      this.shopHeight + this.shopY,
      0xFF151C18.toInt()
    )

    graphics.fill(
      this.tabsBeginX,
      this.tabsBeginY + this.tabHeight + 1,
      this.tabsBeginX + this.tabsTotalWidth,
      this.tabsBeginY + this.tabHeight + 2,
      0xFF344036.toInt()
    )

    graphics.fill(
      this.shopCatalogListRight + 10,
      this.shopCatalogListTop,
      this.shopCatalogListRight + 11,
      this.shopCatalogListBottom,
      0xFF344036.toInt()
    )

    val activeItem = this.activeItem
    if (activeItem != null) {
      graphics.drawWordWrap(font,
        activeItem.getDescriptionComponent(),
        this.shopItemInfoLeft,
        this.shopItemInfoTop,
        this.shopItemInfoRight - this.shopItemInfoLeft,
        0xFFECF0E6.toInt()
      )

      val delimY = (this.shopItemInfoTop + this.shopItemInfoHeight * 0.4).toInt()

      graphics.fill(this.shopItemInfoLeft, delimY, this.shopItemInfoRight, delimY + 1, 0xFF344036.toInt())

      graphics.drawString(font,
        Component.translatable("militarygames.shop.item_uses"),
        this.shopItemInfoLeft,
        delimY + 6,
        0xFFA1AE9E.toInt()
      )

      val usesItems = activeItem.uses.map { id -> ShopCatalog.get(id) ?: throw IllegalStateException(id) }

      val gridItemsInRow = 3

      val gridX = this.shopItemInfoLeft
      val gridY = delimY + 6 + font.lineHeight + 5

      val gridGap = 5

      val gridItemWidth = (this.shopItemInfoWidth - (gridGap * (gridItemsInRow - 1))) / gridItemsInRow
      val gridItemHeight = 20

      usesItems.forEachIndexed { index, usedItem ->
        val row = index.floorDiv(gridItemsInRow)
        val column = index % gridItemsInRow

        val x = gridX + (gridItemWidth + gridGap) * column
        val y = gridY + (gridItemHeight + gridGap) * row

        graphics.fill(
          x, y,
          x + gridItemWidth,
          y + gridItemHeight,
          0xFF344036.toInt()
        )
        graphics.fill(
          x + 1, y + 1,
          x + gridItemWidth - 1,
          y + gridItemHeight - 1,
          0xFF202A23.toInt()
        )

        ScrollingTextRenderer.draw(
          graphics, font,
          usedItem.getNameComponent(),
          x + 5,
//          y + (gridItemHeight / 2) - (font.lineHeight / 2),
          y + 5,
          x + gridItemWidth - 5,
          y + gridItemHeight - 5,
          0xFFECF0E6.toInt()
        )
      }
    }
    else {
      val pose = graphics.pose()
      pose.pushPose()
      try {
        val textScale = 2.0

        val text = Component.translatable(
          if (this.activeCategory == ShopCategory.VEHICLES)
               { "militarygames.shop.select_vehicle_on_left" }
          else { "militarygames.shop.select_item_on_left" }
        )
        val textWidth = font.width(text)

        val textCenterX = this.shopItemInfoLeft + this.shopItemInfoWidth / 2
        val textCenterY = this.shopItemInfoTop + this.shopItemInfoHeight / 2

        pose.translate(
          textCenterX - (textWidth * textScale / 2),
          textCenterY - (font.lineHeight * textScale / 2),
          0.0)
        pose.scale(textScale.toFloat(), textScale.toFloat(), 1f)

        graphics.drawString(font, text, 0, 0, 0xFFECF0E6.toInt())
      }
      finally {
        pose.popPose()
      }
    }

    super.render(graphics, mouseX, mouseY, partialTick)
  }

  private class ShopTabButton(
    x: Int, y: Int, width: Int, height: Int,
    private val font: Font,
    private val category: ShopCategory,
    private val parent: ShopScreen
  ) : AbstractWidget(x, y, width, height, Component.translatable(category.translationKey)) {
    override fun renderWidget(graphics: GuiGraphics, mouseX: Int, mouseY: Int, partialTick: Float) {
      val categoryName = Component.translatable(category.translationKey)

      val tabNameX = this.x + (this.width / 2)
      val tabNameY = (this.y + (this.height / 2.2)).roundToInt()

      var textColor = 0xFFA1AE9E.toInt()

      val active = this.parent.activeCategory == this.category
      if (active || this.isHoveredOrFocused) {
        textColor = 0xFFC2DA79.toInt()

        graphics.fill(
          this.x, this.y,
          this.x + this.width, this.y + this.height,
          0xFF303D28.toInt()
        )

        graphics.fill(
          this.x, this.y + this.height,
          this.x + this.width, this.y + this.height + 2,
          0xFFC2DA79.toInt()
        )
      }

      graphics.drawCenteredString(this.font, categoryName, tabNameX, tabNameY, textColor)
    }

    override fun updateWidgetNarration(output: NarrationElementOutput) {
      this.defaultButtonNarrationText(output)
    }

    override fun onClick(x: Double, y: Double) {
      this.parent.activeCategory = this.category
    }
  }

  private class ShopCatalogList(
    minecraft: Minecraft,
    left: Int,
    top: Int,
    right: Int,
    bottom: Int,
    private val itemWidth: Int,
    itemHeight: Int,
    private val parent: ShopScreen
  ): ObjectSelectionList<ShopCatalogList.Entry>(
    minecraft,
    right - left,
    bottom - top,
    top,
    bottom,
    itemHeight
  ) {
    init {
      this.setLeftPos(left)
      this.setRenderBackground(false)
      this.setRenderTopAndBottom(false)
      this.setRenderSelection(false)
    }

    override fun getRowWidth(): Int {
      return this.itemWidth
    }

    override fun getScrollbarPosition(): Int {
      return this.x1 - 6
    }

    fun addProduct(product: ShopItem) {
      this.addEntry(Entry(this.minecraft, product, this.parent))
    }

    fun setProducts(products: Iterable<ShopItem>) {
      this.clearEntries()
      products.forEach(::addProduct)
    }

    private class Entry(
      private val minecraft: Minecraft,
      private val item: ShopItem,
      private val parent: ShopScreen
    ) : ObjectSelectionList.Entry<Entry>() {
      override fun getNarration(): Component = this.item.getNameComponent()

      override fun render(
        graphics: GuiGraphics,
        index: Int,
        top: Int,
        left: Int,
        width: Int,
        height: Int,
        mouseX: Int,
        mouseY: Int,
        hovering: Boolean,
        partialTick: Float
      ) {
        val isActive = this.item == this.parent.activeItem

        var nameColor: Int = 0xFFCDD4C9.toInt()
        var costColor: Int = 0xFFA1AE9E.toInt()

        if (isActive || hovering) {
          nameColor = 0xFFECF0E6.toInt()
          costColor = 0xFFC2DA79.toInt()

          graphics.fill(
            left, top,
            left + width, top + height,
            0xFF6F8548.toInt()
          )

          graphics.fill(
            left + 1, top + 1,
            left + width - 1, top + height - 1,
            0xFF303D28.toInt()
          )

          graphics.fill(
            left, top,
            left + 2, top + height,
            0xFFC2DA79.toInt()
          )
        }
        else {
          graphics.fill(
            left, top,
            left + width, top + height,
            0xFF1A231D.toInt()
          )
        }

        val item = ForgeRegistries.ITEMS.getValue(ResourceLocation.fromNamespaceAndPath("minecraft", "netherite_block"))!!
        renderItemScaled(graphics, ItemStack(item, 1), left + 6, top + 5, 1.7)

        val itemName = this.item.getNameComponent().copy()
        if (isActive) {
          itemName.withStyle(ChatFormatting.BOLD)
        }

        val font = this.minecraft.font
        graphics.drawString(font,
          itemName,
          left + 6 + (height - 6) + 5,
          top + (height / 2) - (font.lineHeight / 2),
          nameColor)

        val costFormatted = Component.literal(DecimalFormat.getCurrencyInstance(Locale.US).format(this.item.cost))
        val costFormattedWidth = font.width(costFormatted)

        graphics.drawString(font,
          costFormatted,
          left + width - 5 - costFormattedWidth,
          top + (height / 2) - (font.lineHeight / 2),
          costColor)
      }

      override fun mouseClicked(mouseX: Double, mouseY: Double, button: Int): Boolean {
        if (button != 0) return false
        this.parent.activeItem = this.item
        return true
      }
    }
  }
}
