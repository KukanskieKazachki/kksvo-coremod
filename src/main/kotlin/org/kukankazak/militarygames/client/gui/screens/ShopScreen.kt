package org.kukankazak.militarygames.client.gui.screens

import com.mojang.blaze3d.platform.Lighting
import com.mojang.blaze3d.systems.RenderSystem
import com.mojang.math.Axis
import net.minecraft.ChatFormatting
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.Font
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.components.AbstractWidget
import net.minecraft.client.gui.components.ObjectSelectionList
import net.minecraft.client.gui.narration.NarrationElementOutput
import net.minecraft.client.gui.screens.Screen
import net.minecraft.client.renderer.LightTexture
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.Entity
import net.minecraft.world.item.ItemStack
import net.minecraftforge.registries.ForgeRegistries
import org.kukankazak.militarygames.client.data.teams.ClientTeamSyncData
import org.kukankazak.militarygames.client.gui.ScrollingTextRenderer
import org.kukankazak.militarygames.client.sounds.ModSounds
import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.common.shop.ShopCatalog
import org.kukankazak.militarygames.common.shop.ShopCategory
import org.kukankazak.militarygames.common.shop.ShopItem
import org.kukankazak.militarygames.network.NetworkController
import org.kukankazak.militarygames.network.packets.c2s.ShopPurchaseC2SPacket
import java.text.DecimalFormat
import java.time.Instant
import java.time.temporal.ChronoUnit
import java.util.*
import kotlin.math.abs
import kotlin.math.roundToInt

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

  private var usedItemsBlockLeft = 0
  private var usedItemsBlockTop = 0
  private var usedItemsBlockRight = 0

  private var usedItemsGridItemsInRow = 3
  private var usedItemsGridGap = 5

  private var usedItemsGridLeft = 0
  private var usedItemsGridTop = 0
  private var usedItemsGridItemWidth = 0
  private var usedItemsGridItemHeight = 0

  private var quantityInputGap = 0
  private var quantityInputWidth = 0
  private var quantityInputHeight = 0
  private var quantityInputLeft = 0
  private var quantityInputTop = 0
  private var quantityInputRight = 0
  private var quantityInputBottom = 0
  private var quantityInputButtonsWidth = 0
  private var quantityInputEditBoxWidth = 0
  private var quantityInputEditBoxLeft = 0
  private var quantityInputEditBoxRight = 0

  //
  // State
  //

  private var activeCategory: ShopCategory = ShopCategory.WEAPONS
    set(value) {
      field = value
      this.onActiveCategoryChanged()
    }

  private var activeItem: ShopItem? = null
    set(value) {
      field = value
      this.onActiveItemChanged()
    }

  private var wantToScrollToActiveItem = false
  private var restoreCategoryScrollTo: Double? = null

  private var itemQuantity: Int = 1

  private var lastPurchaseInstant = Instant.now()
  private var processingPurchase: Boolean = false
  private var infoString: Component = Component.empty()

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

    this.usedItemsBlockLeft = this.shopItemInfoLeft
    this.usedItemsBlockTop = (this.shopItemInfoTop + this.shopItemInfoHeight * 0.5).toInt()
    this.usedItemsBlockRight = this.shopItemInfoRight

    this.usedItemsGridLeft = this.shopItemInfoLeft
    this.usedItemsGridTop = this.usedItemsBlockTop + 6 + font.lineHeight + 5
    this.usedItemsGridItemWidth = (this.shopItemInfoWidth - (this.usedItemsGridGap * (this.usedItemsGridItemsInRow - 1))) / this.usedItemsGridItemsInRow
    this.usedItemsGridItemHeight = 20

    this.quantityInputGap = 5
    this.quantityInputWidth = (this.shopItemInfoWidth / 1.8).toInt()
    this.quantityInputHeight = 26
    this.quantityInputButtonsWidth = this.quantityInputWidth / 6
    this.quantityInputRight = this.shopItemInfoRight
    this.quantityInputBottom = this.shopItemInfoBottom - 30 - 5
    this.quantityInputTop = this.quantityInputBottom - this.quantityInputHeight
    this.quantityInputLeft = this.quantityInputRight - this.quantityInputWidth
    this.quantityInputEditBoxLeft = this.quantityInputLeft + (this.quantityInputButtonsWidth * 2) + (this.quantityInputGap * 2)
    this.quantityInputEditBoxRight = this.quantityInputRight - (this.quantityInputButtonsWidth * 2) - (this.quantityInputGap * 2)
    this.quantityInputEditBoxWidth = this.quantityInputWidth - (this.quantityInputButtonsWidth * 4) - (this.quantityInputGap * 4)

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

    if (this.restoreCategoryScrollTo != null) {
      shopItemListWidget.scrollAmount = this.restoreCategoryScrollTo!!
      this.restoreCategoryScrollTo = null
    }

    this.addRenderableWidget(shopItemListWidget)

    val activeItem = this.activeItem
    if (activeItem != null) {
      if (this.wantToScrollToActiveItem) {
        this.wantToScrollToActiveItem = false

        val itemIndex = activeCatalog.indexOf(activeItem)
        if (itemIndex == activeCatalog.size-1) {
          shopItemListWidget.scrollAmount = shopItemListWidget.maxScroll.toDouble()
        }
        else {
          shopItemListWidget.scrollAmount =
            (shopItemListWidget.getItemTop(itemIndex+1) - (this.shopCatalogListBottom - this.shopCatalogListTop)).toDouble()
        }
      }

      val usesItems = activeItem.uses.map { id -> ShopCatalog.get(id) ?: throw IllegalStateException(id) }

      usesItems.forEachIndexed { index, usedItem ->
        val row = index.floorDiv(this.usedItemsGridItemsInRow)
        val column = index % this.usedItemsGridItemsInRow

        val x = this.usedItemsGridLeft + (this.usedItemsGridItemWidth + this.usedItemsGridGap) * column
        val y = this.usedItemsGridTop + (this.usedItemsGridItemHeight + this.usedItemsGridGap) * row

        val screen = this
        this.addRenderableWidget(
          object : AbstractWidget(x, y,
            this.usedItemsGridItemWidth,
            this.usedItemsGridItemHeight,
            usedItem.getNameComponent()
          ) {
            override fun renderWidget(graphics: GuiGraphics, mouseX: Int, mouseY: Int, partialTick: Float) {
              graphics.fill(
                x, y,
                x + screen.usedItemsGridItemWidth,
                y + screen.usedItemsGridItemHeight,
                0xFF344036.toInt()
              )
              graphics.fill(
                x + 1, y + 1,
                x + screen.usedItemsGridItemWidth - 1,
                y + screen.usedItemsGridItemHeight - 1,
                0xFF202A23.toInt()
              )

              ScrollingTextRenderer.draw(
                graphics, font,
                usedItem.getNameComponent(),
                x + 5,
                y + 5,
                x + screen.usedItemsGridItemWidth - 5,
                y + screen.usedItemsGridItemHeight - 5,
                0xFFECF0E6.toInt()
              )
            }

            override fun updateWidgetNarration(output: NarrationElementOutput)
              = this.defaultButtonNarrationText(output)

            override fun onClick(x: Double, y: Double) {
              screen.activeCategory = usedItem.category
              screen.wantToScrollToActiveItem = true
              screen.activeItem = usedItem
            }
          }
        )
      }

      val isVehicle = this.activeCategory == ShopCategory.VEHICLES

      if (!isVehicle) {
        this.addRenderableWidget(
          ItemQuantityButton(
            this.quantityInputLeft,
            this.quantityInputTop,
            this.quantityInputButtonsWidth,
            this.quantityInputHeight,
            this.font,
            -64,
            this
          )
        )

        this.addRenderableWidget(
          ItemQuantityButton(
            this.quantityInputLeft + this.quantityInputButtonsWidth + this.quantityInputGap,
            this.quantityInputTop,
            this.quantityInputButtonsWidth,
            this.quantityInputHeight,
            this.font,
            -1,
            this
          )
        )

        this.addRenderableWidget(
          ItemQuantityButton(
            this.quantityInputRight - (this.quantityInputButtonsWidth * 2) - this.quantityInputGap,
            this.quantityInputTop,
            this.quantityInputButtonsWidth,
            this.quantityInputHeight,
            this.font,
            1,
            this
          )
        )

        this.addRenderableWidget(
          ItemQuantityButton(
            this.quantityInputRight - this.quantityInputButtonsWidth,
            this.quantityInputTop,
            this.quantityInputButtonsWidth,
            this.quantityInputHeight,
            this.font,
            64,
            this
          )
        )
      }

      val purchaseButtonHeight = 30

      val x = this.shopItemInfoRight - this.quantityInputWidth
      val y = this.shopItemInfoBottom - purchaseButtonHeight
      val screen = this
      this.addRenderableWidget(
        object : AbstractWidget(x, y,
          this.quantityInputWidth,
          purchaseButtonHeight,
          Component.translatable("militarygames.shop.purchase_button_text")
        ) {
          override fun renderWidget(graphics: GuiGraphics, mouseX: Int, mouseY: Int, partialTick: Float) {
            val totalCost = activeItem.cost * screen.itemQuantity
            val canBeBought = totalCost <= ClientTeamSyncData.balance

            var buttonColor = 0xFFC2DA79.toInt()
            if (!canBeBought || screen.processingPurchase)
              buttonColor = 0xFFAEB3A1.toInt()

            graphics.fill(
              this.x,
              this.y,
              this.x + this.width,
              this.y + this.height,
              buttonColor
            )

            graphicsTranslateAndScale(graphics,
              this.x + 10,
              this.y + (this.height / 2) - (font.lineHeight * 2 / 2) + 2,
              2.0
            ) {
              graphics.drawString(
                font,
                Component.translatable("militarygames.shop.purchase_button_text"),
                0, 0, 0xFF1C2716.toInt(), false
              )
            }
          }

          override fun updateWidgetNarration(output: NarrationElementOutput)
            = this.defaultButtonNarrationText(output)

          override fun onClick(x: Double, y: Double) {
            if (screen.processingPurchase)
              return
            if (ChronoUnit.MILLIS.between(screen.lastPurchaseInstant, Instant.now()) < 300)
              return
            val totalCost = activeItem.cost * screen.itemQuantity
            if (totalCost >= ClientTeamSyncData.balance) {
              // Bypass the server
              ModSounds.playForUI(ModSounds.SAD)
              screen.infoString = Component.translatable("militarygames.shop.purchase_response.failure.not_enough_money")
                .withStyle(ChatFormatting.RED)
              return
            }
            screen.lastPurchaseInstant = Instant.now()
            screen.infoString = Component.empty()
            screen.processingPurchase = true
            NetworkController.sendPacketToServer(ShopPurchaseC2SPacket(screen.activeItem!!.id, screen.itemQuantity))
            screen.itemQuantity = 1
          }
        }
      )
    }
  }

  fun processPurchaseResponse(isSuccess: Boolean, info: Component) {
    ModSounds.playForUI(if (isSuccess) { ModSounds.CASH } else { ModSounds.SAD })
    this.infoString = info
    this.processingPurchase = false
  }

  private fun getAvailableShopItemsInCategory(category: ShopCategory): List<ShopItem> {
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

  private fun onActiveItemChanged() {
    this.itemQuantity = 1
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
      val nameScale = 1.2

      graphicsTranslateAndScale(graphics,
        this.shopItemInfoLeft,
        this.shopItemInfoTop,
        nameScale
      ) {
        graphics.drawString(font, activeItem.getNameComponent(), 0, 0, 0xFFECF0E6.toInt())
      }

      graphics.drawWordWrap(font,
        activeItem.getDescriptionComponent(),
        this.shopItemInfoLeft,
        this.shopItemInfoTop + (font.lineHeight * nameScale).toInt() + 15,
        this.shopItemInfoRight - this.shopItemInfoLeft,
        0xFFECF0E6.toInt()
      )

      if (!activeItem.uses.isEmpty()) {
        graphics.fill(
          this.usedItemsBlockLeft, this.usedItemsBlockTop,
          this.usedItemsBlockRight, this.usedItemsBlockTop + 1,
          0xFF344036.toInt())

        graphics.drawString(font,
          Component.translatable("militarygames.shop.item_uses"),
          this.usedItemsBlockLeft,
          this.usedItemsBlockTop + 6,
          0xFFA1AE9E.toInt()
        )
      }

      graphics.drawString(font,
        Component.translatable("militarygames.shop.total_cost"),
        this.shopItemInfoLeft,
        this.shopItemInfoBottom - font.lineHeight - 5 -  4 - font.lineHeight,
        0xFFA1AE9E.toInt())

      val totalCost = activeItem.cost * this.itemQuantity
      val costFormatted = Component.literal(DecimalFormat.getCurrencyInstance(Locale.US).format(totalCost))

      graphicsTranslateAndScale(graphics,
        this.shopItemInfoLeft,
        this.shopItemInfoBottom - font.lineHeight - 5,
        2.0
      ) {
        graphics.drawString(font, costFormatted, 0, 0, 0xFFC2DA79.toInt())
      }

      val isVehicle = this.activeCategory == ShopCategory.VEHICLES
      if (!isVehicle) {
        graphics.fill(
          this.quantityInputEditBoxLeft,
          this.quantityInputTop,
          this.quantityInputEditBoxRight,
          this.quantityInputBottom,
          0xFF8A9F61.toInt()
        )

        graphics.fill(
          this.quantityInputEditBoxLeft + 1,
          this.quantityInputTop + 1,
          this.quantityInputEditBoxRight - 1,
          this.quantityInputBottom - 1,
          0xFF0E1611.toInt()
        )

        graphics.drawCenteredString(
          this.font,
          this.itemQuantity.toString(),
          this.quantityInputEditBoxLeft + (this.quantityInputEditBoxWidth / 2),
          this.quantityInputTop + (this.quantityInputHeight / 2) - (this.font.lineHeight / 2),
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

    graphics.drawString(font, this.infoString,
      this.shopX + this.shopWidth - font.width(this.infoString),
      this.shopY + this.shopHeight + 5,
      0xFFFFFFFF.toInt())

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

  private class ItemQuantityButton(
    x: Int, y: Int, width: Int, height: Int,
    private val font: Font,
    private val amount: Int,
    private val parent: ShopScreen
  ) : AbstractWidget(x, y, width, height, Component.literal(amount.toString())) {
    override fun renderWidget(graphics: GuiGraphics, mouseX: Int, mouseY: Int, partialTick: Float) {
      graphics.fill(
        this.x,
        this.y,
        this.x + this.width,
        this.y + this.height,
        0xFF344036.toInt()
      )

      graphics.fill(
        this.x + 1,
        this.y + 1,
        this.x + this.width - 1,
        this.y + this.height - 1,
        0xFF202A23.toInt()
      )

      val sign = if (this.amount > 0) { '+' } else { '-' }

      graphics.drawCenteredString(font,
        Component.literal("$sign ${abs(this.amount)}"),
        this.x + this.width / 2,
        this.y + (this.height / 2) - (font.lineHeight / 2),
        0xFFA1AE9E.toInt()
      )
    }

    override fun updateWidgetNarration(output: NarrationElementOutput) = this.defaultButtonNarrationText(output)

    override fun onClick(x: Double, y: Double) {
      if (this.amount == 64 && this.parent.itemQuantity == 1) {
        this.parent.itemQuantity = 64
      }
      else {
        this.parent.itemQuantity = (this.parent.itemQuantity + this.amount).coerceIn(1, 99999)
      }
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

    fun getItemTop(index: Int): Int {
      return this.getRowTop(index)
    }

    fun getItemBottom(index: Int): Int {
      return this.getRowBottom(index)
    }

    fun addProduct(product: ShopItem) {
      var renderer: (graphics: GuiGraphics, left: Int, top: Int, partialTick: Float) -> Unit = { g,l,t,p -> }

      if (!product.iconIsEntity) {
        if (ForgeRegistries.ITEMS.containsKey(product.iconItemOrEntityId)) {
          val item = ForgeRegistries.ITEMS.getValue(product.iconItemOrEntityId)
          if (item != null) {
            renderer = { graphics, left, top, partialTick ->
              renderItemScaled(graphics, ItemStack(item, 1), left + 6, top + 5, 1.7)
            }
          }
        }
      }
      else {
        if (ForgeRegistries.ENTITY_TYPES.containsKey(product.iconItemOrEntityId)) {
          val entityType = ForgeRegistries.ENTITY_TYPES.getValue(product.iconItemOrEntityId)
          if (entityType != null) {
            val mc = Minecraft.getInstance()
            val level = mc.level
            if (level != null) {
              val entity = entityType.create(level)
              if (entity != null) {
                entity.setPos(0.0, 0.0, 0.0)
                renderer = { graphics, left, top, partialTick ->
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
            }
          }
        }
      }

      this.addEntry(Entry(this.minecraft, product, this.parent, renderer))
    }

    fun setProducts(products: Iterable<ShopItem>) {
      this.clearEntries()
      products.forEach(::addProduct)
    }

    private class Entry(
      private val minecraft: Minecraft,
      private val item: ShopItem,
      private val parent: ShopScreen,
      private val iconRenderer: (graphics: GuiGraphics, left: Int, top: Int, partialTick: Float) -> Unit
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

        this.iconRenderer(graphics, left, top, partialTick)

        val itemName = this.item.getNameComponent().copy()
        if (isActive) {
          itemName.withStyle(ChatFormatting.BOLD)
        }

        val font = this.minecraft.font
        graphics.enableScissor(left, top, left + width - 50, top + height)
        graphics.drawString(font,
          itemName,
          left + 6 + (height - 6) + 5,
          top + (height / 2) - (font.lineHeight / 2),
          nameColor)
        graphics.disableScissor()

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
        this.parent.restoreCategoryScrollTo = this.list.scrollAmount
        this.parent.activeItem = this.item
        return true
      }
    }
  }
}
