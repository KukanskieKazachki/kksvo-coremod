package org.kukankazak.militarygames.mixin;

import org.kukankazak.militarygames.common.inventory.InventoryLocks;

import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerMenu.class)
public abstract class AbstractContainerMenuMixin {
  @Shadow
  @Final
  public NonNullList<Slot> slots;

  @Shadow
  public abstract ItemStack getCarried();

  @Inject(
    method = "clicked",
    at = @At("HEAD"),
    cancellable = true
  )
  private void militarygames$preventProtectedItemMovement(
    int slotId,
    int button,
    ClickType clickType,
    Player player,
    CallbackInfo ci
  ) {
    if (
      InventoryLocks.shouldBlockMenuClick(
        this.slots,
        slotId,
        button,
        clickType,
        player,
        this.getCarried()
      )
    ) {
      ci.cancel();
    }
  }
}
