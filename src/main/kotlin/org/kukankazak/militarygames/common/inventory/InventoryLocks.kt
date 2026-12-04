package org.kukankazak.militarygames.common.inventory

import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag
import net.minecraft.nbt.Tag
import net.minecraft.world.Container
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.ClickType
import net.minecraft.world.inventory.Slot
import net.minecraft.world.item.ItemStack
import top.theillusivec4.curios.api.CuriosApi

object InventoryLocks {
  private const val BOUND_TAG = "militarygames_inventory_bound"
  private const val FIXED_TAG = "militarygames_fixed_at"

  private const val FIXED_DATA = "militarygames_fixed_items"
  private const val PENDING_DATA = "militarygames_pending_items"

  // ---------------------------------------------------------------------------
  // ItemStack identification
  // ---------------------------------------------------------------------------

  @JvmStatic
  fun isInventoryBound(stack: ItemStack): Boolean {
    if (stack.isEmpty) return false

    val tag = stack.tag ?: return false

    return tag.getBoolean(BOUND_TAG) ||
      tag.contains(FIXED_TAG, Tag.TAG_STRING.toInt())
  }

  @JvmStatic
  fun isFixed(stack: ItemStack): Boolean {
    if (stack.isEmpty) return false

    return stack.tag?.contains(FIXED_TAG, Tag.TAG_STRING.toInt()) == true
  }

  private fun isFixedAt(stack: ItemStack, key: String): Boolean {
    if (!isFixed(stack)) return false

    return stack.tag!!.getString(FIXED_TAG) == key
  }

  private fun markBound(stack: ItemStack, fixedKey: String? = null): ItemStack {
    val result = stack.copy()
    val tag = result.getOrCreateTag()

    tag.putBoolean(BOUND_TAG, true)

    if (fixedKey != null) {
      tag.putString(FIXED_TAG, fixedKey)
    }

    return result
  }

  // ---------------------------------------------------------------------------
  // Player inventory slot identification
  // ---------------------------------------------------------------------------

  @JvmStatic
  fun isPlayerStorageSlot(container: Container, index: Int): Boolean {
    // 0-8: hotbar
    // 9-35: main inventory
    // 36-39: armor
    // 40: offhand
    return container is Inventory && index in 0..40
  }

  // ---------------------------------------------------------------------------
  // Giving inventory-bound items
  // ---------------------------------------------------------------------------

  fun giveInventoryBound(player: Player, stack: ItemStack, slot: Int = -1) {
    if (stack.isEmpty) return

    val protected = markBound(stack)
    val remainder = protected.copy()

    player.inventory.add(slot, remainder)

    if (!remainder.isEmpty) {
      queuePending(player, remainder)
    }

    broadcastInventoryChanges(player)
  }

  // ---------------------------------------------------------------------------
  // Locking normal inventory slots
  // ---------------------------------------------------------------------------

  fun lockInventorySlot(
    player: Player,
    index: Int,
    stack: ItemStack
  ): Boolean {
    if (index !in 0..40 || stack.isEmpty || isFixed(stack)) {
      return false
    }

    if (!player.inventory.getItem(index).isEmpty) {
      return false
    }

    val key = "inventory|$index"
    val fixed = markBound(stack, key)

    saveFixed(player, key, fixed)

    player.inventory.setItem(index, fixed)

    broadcastInventoryChanges(player)

    return true
  }

  // ---------------------------------------------------------------------------
  // Locking Curios slots
  // ---------------------------------------------------------------------------

  fun lockCuriosSlot(
    player: Player,
    slotType: String,
    index: Int,
    stack: ItemStack
  ): Boolean {
    if (stack.isEmpty || isFixed(stack)) {
      return false
    }

    val curios = CuriosApi.getCuriosInventory(player).orElse(null)
      ?: return false

    val slotHandler = curios.getStacksHandler(slotType).orElse(null)
      ?: return false

    if (index !in 0 until slotHandler.slots) {
      return false
    }

    if (!slotHandler.stacks.getStackInSlot(index).isEmpty) {
      return false
    }

    val key = "curios|$slotType|$index"
    val fixed = markBound(stack, key)

    saveFixed(player, key, fixed)

    curios.setEquippedCurio(slotType, index, fixed)

    broadcastInventoryChanges(player)

    return true
  }

  // ---------------------------------------------------------------------------
  // Persistent storage for fixed items
  // ---------------------------------------------------------------------------

  private fun saveFixed(
    player: Player,
    key: String,
    stack: ItemStack
  ) {
    val data = player.persistentData.getCompound(FIXED_DATA)

    data.put(key, stack.save(CompoundTag()))

    player.persistentData.put(FIXED_DATA, data)
  }

  // ---------------------------------------------------------------------------
  // Pending items
  //
  // Used when we need to preserve an item but the inventory is full.
  // ---------------------------------------------------------------------------

  fun queuePending(player: Player, stack: ItemStack) {
    if (stack.isEmpty) return

    val pending = player.persistentData.getList(
      PENDING_DATA,
      Tag.TAG_COMPOUND.toInt()
    )

    pending.add(stack.save(CompoundTag()))

    player.persistentData.put(PENDING_DATA, pending)
  }

  // ---------------------------------------------------------------------------
  // Container click protection
  // ---------------------------------------------------------------------------

  @JvmStatic
  fun shouldBlockMenuClick(
    slots: List<Slot>,
    slotId: Int,
    button: Int,
    clickType: ClickType,
    player: Player,
    carried: ItemStack
  ): Boolean {
    val slot = slots.getOrNull(slotId)

    val isPlayerSlot = slot != null &&
      isPlayerStorageSlot(slot.container, slot.containerSlot)

    // Fixed items must never be moved, even between player inventory slots.
    if (isFixed(carried)) {
      return true
    }

    if (slot != null) {
      val stack = slot.item

      if (isFixed(stack)) {
        return true
      }

      // Protected items can only exist in the player's own inventory.
      if (isInventoryBound(stack) && !isPlayerSlot) {
        return true
      }

      // Shift-click tries to automatically move an item to another inventory.
      if (
        clickType == ClickType.QUICK_MOVE &&
        isInventoryBound(stack)
      ) {
        return true
      }

      // Prevent throwing or cloning a protected item.
      if (
        clickType == ClickType.THROW ||
        clickType == ClickType.CLONE
      ) {
        if (isInventoryBound(stack)) {
          return true
        }
      }
    }

    // A protected item on the cursor can only be placed in player storage.
    if (isInventoryBound(carried) && !isPlayerSlot) {
      return true
    }

    // Number-key swaps and offhand swaps.
    if (clickType == ClickType.SWAP) {
      val inventoryIndex = when {
        button in 0..8 -> button
        button == 40 -> 40
        else -> -1
      }

      if (inventoryIndex >= 0) {
        val swappedStack = player.inventory.getItem(inventoryIndex)

        if (isFixed(swappedStack)) {
          return true
        }

        if (isInventoryBound(swappedStack) && !isPlayerSlot) {
          return true
        }
      }
    }

    // Double-click collection can pull matching stacks from other containers.
    // Avoid it while protected items are present in this menu.
    if (
      clickType == ClickType.PICKUP_ALL &&
      (isInventoryBound(carried) || slots.any {
        isInventoryBound(it.item)
      })
    ) {
      return true
    }

    return false
  }

  // ---------------------------------------------------------------------------
  // Restoring fixed slots
  // ---------------------------------------------------------------------------

  private fun enforceFixedSlots(player: Player): Boolean {
    val fixedData = player.persistentData.getCompound(FIXED_DATA)
    var changed = false

    for (key in fixedData.allKeys.toList()) {
      val saved = ItemStack.of(fixedData.getCompound(key))

      if (saved.isEmpty) continue

      val parts = key.split("|", limit = 3)

      when (parts.firstOrNull()) {
        "inventory" -> {
          val index = parts.getOrNull(1)?.toIntOrNull() ?: continue

          if (restoreInventorySlot(player, index, key, saved)) {
            changed = true
          }
        }

        "curios" -> {
          val slotType = parts.getOrNull(1) ?: continue
          val index = parts.getOrNull(2)?.toIntOrNull() ?: continue

          if (restoreCuriosSlot(player, slotType, index, key, saved)) {
            changed = true
          }
        }
      }
    }

    return changed
  }

  private fun restoreInventorySlot(
    player: Player,
    index: Int,
    key: String,
    saved: ItemStack
  ): Boolean {
    if (index !in 0..40) return false

    val inventory = player.inventory
    val current = inventory.getItem(index)

    if (isFixedAt(current, key)) {
      return false
    }

    // Don't overwrite another fixed item if some external code put it here.
    if (isFixed(current)) {
      return false
    }

    if (!current.isEmpty) {
      val displaced = current.copy()

      insertIntoInventory(player, index, displaced)

      // Preserve anything that did not fit.
      if (!displaced.isEmpty) {
        queuePending(player, displaced)
      }
    }

    inventory.setItem(index, saved.copy())

    return true
  }

  private fun restoreCuriosSlot(
    player: Player,
    slotType: String,
    index: Int,
    key: String,
    saved: ItemStack
  ): Boolean {
    val curios = CuriosApi.getCuriosInventory(player).orElse(null)
      ?: return false

    val slotHandler = curios.getStacksHandler(slotType).orElse(null)
      ?: return false

    if (index !in 0 until slotHandler.slots) {
      return false
    }

    val current = slotHandler.stacks.getStackInSlot(index)

    if (isFixedAt(current, key)) {
      return false
    }

    if (isFixed(current)) {
      return false
    }

    if (!current.isEmpty) {
      val displaced = current.copy()

      player.inventory.add(displaced)

      if (!displaced.isEmpty) {
        queuePending(player, displaced)
      }
    }

    curios.setEquippedCurio(slotType, index, saved.copy())

    return true
  }

  // ---------------------------------------------------------------------------
  // Insert a stack into the player's inventory, excluding a reserved slot.
  //
  // This is used when restoring a fixed slot, so we don't accidentally put
  // the displaced item straight back into the slot we're reserving.
  // ---------------------------------------------------------------------------

  private fun insertIntoInventory(
    player: Player,
    excludedIndex: Int,
    stack: ItemStack
  ) {
    val inventory = player.inventory

    // First merge with existing compatible stacks.
    for (index in 0..40) {
      if (index == excludedIndex || stack.isEmpty) continue

      val target = inventory.getItem(index)

      if (target.isEmpty || isFixed(target)) continue

      if (
        ItemStack.isSameItemSameTags(target, stack) &&
        target.count < target.maxStackSize
      ) {
        val amount = minOf(
          stack.count,
          target.maxStackSize - target.count
        )

        target.grow(amount)
        stack.shrink(amount)
      }
    }

    // Then use empty slots.
    for (index in 0..40) {
      if (index == excludedIndex || stack.isEmpty) continue

      if (!inventory.getItem(index).isEmpty) continue

      val amount = minOf(stack.count, stack.maxStackSize)
      val moved = stack.copy()

      moved.count = amount

      inventory.setItem(index, moved)
      stack.shrink(amount)
    }
  }

  // ---------------------------------------------------------------------------
  // Restore pending inventory-bound items
  // ---------------------------------------------------------------------------

  private fun restorePending(player: Player): Boolean {
    val pending = player.persistentData.getList(
      PENDING_DATA,
      Tag.TAG_COMPOUND.toInt()
    )

    if (pending.isEmpty()) return false

    val remaining = ListTag()

    for (index in 0 until pending.size) {
      val stack = ItemStack.of(pending.getCompound(index))

      if (stack.isEmpty) continue

      player.inventory.add(stack)

      if (!stack.isEmpty) {
        remaining.add(stack.save(CompoundTag()))
      }
    }

    if (remaining.isEmpty()) {
      player.persistentData.remove(PENDING_DATA)
    } else {
      player.persistentData.put(PENDING_DATA, remaining)
    }

    return true
  }

  // ---------------------------------------------------------------------------
  // Player tick
  // ---------------------------------------------------------------------------

  fun tick(player: Player) {
    // Restore fixed slots before trying to insert pending items.
    val fixedChanged = enforceFixedSlots(player)
    val pendingChanged = restorePending(player)

    if (fixedChanged || pendingChanged) {
      broadcastInventoryChanges(player)
    }
  }

  private fun broadcastInventoryChanges(player: Player) {
    player.inventoryMenu.broadcastChanges()

    if (player.containerMenu !== player.inventoryMenu) {
      player.containerMenu.broadcastChanges()
    }
  }

  // ---------------------------------------------------------------------------
  // Player death/respawn data preservation
  // ---------------------------------------------------------------------------

  fun copyPersistentData(oldPlayer: Player, newPlayer: Player) {
    for (key in arrayOf(FIXED_DATA, PENDING_DATA)) {
      val value = oldPlayer.persistentData.get(key) ?: continue

      newPlayer.persistentData.put(key, value.copy())
    }
  }
}
