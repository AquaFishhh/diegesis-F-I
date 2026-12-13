package com.pockyl.diegesis.mixin.client;

import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.vivecraft.client.VivecraftVRMod;

@Pseudo
@Mixin(targets = "org.vivecraft.client_vr.provider.openvr_lwjgl.VRInputAction", remap = false)
abstract class VivecraftHotbarPriorityMixin {
    @Shadow @Final public KeyMapping keyBinding;

    @Inject(method = "getPriority", at = @At("RETURN"), cancellable = true)
    private void diegesis$keepHotbarButtons(CallbackInfoReturnable<Integer> result) {
        VivecraftVRMod vr = VivecraftVRMod.INSTANCE;
        if (keyBinding == vr.keyHotbarNext || keyBinding == vr.keyHotbarPrev) {
            // Vivecraft arbitrates priority only among actions sharing the same OpenVR input origin.
            result.setReturnValue(Math.max(6, result.getReturnValueI()));
        }
    }
}
