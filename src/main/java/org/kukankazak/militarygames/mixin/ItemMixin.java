package org.kukankazak.militarygames.mixin;

import com.atsuishio.superbwarfare.block.ChargingStationBlock;
import com.atsuishio.superbwarfare.item.weapon.CrowbarItem;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class ItemMixin {
  @Inject(
    method = "useOn",
    at = @At("HEAD"),
    cancellable = true
  )
  private void militarygames$preventProtectedItemDrop(
    UseOnContext context,
    CallbackInfoReturnable<InteractionResult> cir
  ) {
    ItemStack heldItem = context.getItemInHand();

    if (!(heldItem.getItem() instanceof CrowbarItem))
      return;

    Player player = context.getPlayer();

    if (player == null || !player.isShiftKeyDown())
      return;

    var level = context.getLevel();
    var pos = context.getClickedPos();
    var blockState = level.getBlockState(pos);
    var block = blockState.getBlock();

    if (!(block instanceof ChargingStationBlock))
      return;

    if (level.isClientSide) {
      cir.setReturnValue(InteractionResult.SUCCESS);
      return;
    }

    BlockEntity blockEntity = level.getBlockEntity(pos);

    if (blockEntity == null) {
      cir.setReturnValue(InteractionResult.FAIL);
      return;
    }

    ItemStack stationStack = new ItemStack(block.asItem());

    if (stationStack.isEmpty()) {
      cir.setReturnValue(InteractionResult.FAIL);
      return;
    }

    blockEntity.saveToItem(stationStack);

    if (!player.getInventory().add(stationStack)) {
      cir.setReturnValue(InteractionResult.FAIL);
      return;
    }

    level.removeBlock(pos, false);

    cir.setReturnValue(InteractionResult.CONSUME);
  }
}