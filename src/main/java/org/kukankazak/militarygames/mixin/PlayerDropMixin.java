package org.kukankazak.militarygames.mixin;

import org.kukankazak.militarygames.common.inventory.InventoryLocks;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerDropMixin {
  @Inject(
    method = "drop(Lnet/minecraft/world/item/ItemStack;ZZ)Lnet/minecraft/world/entity/item/ItemEntity;",
    at = @At("HEAD"),
    cancellable = true
  )
  private void militarygames$preventProtectedItemDrop(
    ItemStack stack,
    boolean throwRandomly,
    boolean retainOwnership,
    CallbackInfoReturnable<ItemEntity> cir
  ) {
    if (!InventoryLocks.isInventoryBound(stack)) {
      return;
    }

    Player player = (Player) (Object) this;

    // Server-side restoration. The client will receive the corrected
    // inventory state from the server.
    if (!player.level().isClientSide) {
      // Fixed items are restored from their saved slot records.
      if (!InventoryLocks.isFixed(stack)) {
        ItemStack restore = stack.copy();

        player.getInventory().add(restore);

        if (!restore.isEmpty()) {
          InventoryLocks.queuePending(player, restore);
        }
      }
    }

    // Prevent creation and spawning of the dropped ItemEntity.
    cir.setReturnValue(null);
  }
}
