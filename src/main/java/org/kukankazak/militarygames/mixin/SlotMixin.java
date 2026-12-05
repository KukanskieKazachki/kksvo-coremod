package org.kukankazak.militarygames.mixin;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.kukankazak.militarygames.common.inventory.InventoryLocks;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Slot.class)
public abstract class SlotMixin {
  @Shadow
  @Final
  public Container container;

  @Shadow
  public abstract int getContainerSlot();

  @Shadow
  public abstract ItemStack getItem();

  @Inject(
    method = "mayPickup",
    at = @At("HEAD"),
    cancellable = true
  )
  private void militarygames$preventFixedItemPickup(
    Player player,
    CallbackInfoReturnable<Boolean> cir
  ) {
    if (InventoryLocks.isFixed(this.getItem())) {
      cir.setReturnValue(false);
    }
  }

  @Inject(
    method = "mayPlace",
    at = @At("HEAD"),
    cancellable = true
  )
  private void militarygames$preventProtectedPlacement(
    ItemStack incoming,
    CallbackInfoReturnable<Boolean> cir
  ) {
    if (InventoryLocks.isFixed(this.getItem())) {
      cir.setReturnValue(false);
      return;
    }

    if (InventoryLocks.isFixed(incoming)) {
      cir.setReturnValue(false);
      return;
    }

    if (
      InventoryLocks.isInventoryBound(incoming) &&
        !InventoryLocks.isPlayerStorageSlot(this.container, this.getContainerSlot())
    ) {
      cir.setReturnValue(false);
    }
  }
}
