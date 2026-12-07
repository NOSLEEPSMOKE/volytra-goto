package dev.volytragoto.mixin;

import dev.volytragoto.modules.VolytraGoto;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Preserves Goto-driven input when VolytraFly checks which movement keys are held. */
// VolytraFly 0.1.3 moved this hook into a package-private helper.
@Mixin(targets = "com.volytrafly.modules.movement.volytrafly.FlightAvoidance", remap = false)
public abstract class VolytraFlyMixin {
    @Inject(method = "isKeyPhysicallyPressed(Lnet/minecraft/client/KeyMapping;)Z", at = @At("HEAD"), cancellable = true)
    private void volytragoto$heldByGoto(KeyMapping key, CallbackInfoReturnable<Boolean> cir) {
        if (VolytraGoto.isHoldingKey(key)) cir.setReturnValue(true);
    }
}
