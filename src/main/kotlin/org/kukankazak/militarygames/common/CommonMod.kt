package org.kukankazak.militarygames.common

import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.entity.player.Player
import net.minecraftforge.event.TickEvent
import net.minecraftforge.event.entity.item.ItemTossEvent
import net.minecraftforge.event.entity.living.LivingDropsEvent
import net.minecraftforge.event.entity.player.PlayerEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.common.inventory.InventoryLocks

@Mod.EventBusSubscriber(
  modid = TheMod.MOD_ID,
  bus = Mod.EventBusSubscriber.Bus.FORGE
)
object CommonMod {
  @SubscribeEvent
  fun onItemToss(event: ItemTossEvent) {
    if (event.player.level().isClientSide) return

    val thrown = event.entity.item.copy()

    if (!InventoryLocks.isInventoryBound(thrown)) {
      return
    }

    if (!InventoryLocks.isFixed(thrown)) {
      val remaining = thrown.copy()

      event.player.inventory.add(remaining)

      if (!remaining.isEmpty) {
        InventoryLocks.queuePending(event.player, remaining)
      }
    }

    event.isCanceled = true
  }

  @SubscribeEvent
  fun onLivingDrops(event: LivingDropsEvent) {
    val player = event.entity as? Player ?: return

    if (player.level().isClientSide) return

    val iterator = event.drops.iterator()

    while (iterator.hasNext()) {
      val drop: ItemEntity = iterator.next()
      val stack = drop.item

      if (!InventoryLocks.isInventoryBound(stack)) {
        continue
      }

      if (!InventoryLocks.isFixed(stack)) {
        InventoryLocks.queuePending(player, stack)
      }

      iterator.remove()
    }
  }

  @SubscribeEvent
  fun onPlayerClone(event: PlayerEvent.Clone) {
    //InventoryLocks.copyPersistentData(event.original, event.entity)
  }

  @SubscribeEvent
  fun onPlayerTick(event: TickEvent.PlayerTickEvent) {
    if (event.phase != TickEvent.Phase.END) return
    if (event.player.level().isClientSide) return

    InventoryLocks.tick(event.player)
  }
}
