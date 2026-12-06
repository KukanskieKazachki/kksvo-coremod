package org.kukankazak.militarygames.mixin;

import com.atsuishio.superbwarfare.client.screens.WeaponEditScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WeaponEditScreen.EditButton.class)
public abstract class WeaponEditButtonMixin {
  @Inject(
    method = "isActive()Z",
    at = @At("RETURN"),
    cancellable = true
  )
  private void onIsActive(CallbackInfoReturnable<Boolean> cir) {
    if (cir.getReturnValueZ() && !kkmg$additionalIsActiveChecks()) {
      cir.setReturnValue(false);
    }
  }

  @Unique
  private boolean kkmg$additionalIsActiveChecks() {
    var editButton = (WeaponEditScreen.EditButton) (Object) this;
    var type = editButton.getType();
    return type == 5; // Allow only ammoType to be changed
  }
}
