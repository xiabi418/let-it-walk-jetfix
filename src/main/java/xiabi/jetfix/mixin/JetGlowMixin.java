package xiabi.jetfix.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Neutralises the expensive Veil deferred point light. Kept as a second
 * safety net in case some other code path still reaches JetGlow.keep().
 */
@Mixin(targets = "dev.letitwalk.client.JetGlow", remap = false)
public class JetGlowMixin {

    @Inject(
        method = "keep(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;JFF)V",
        at = @At("HEAD"),
        cancellable = true,
        remap = false
    )
    private static void jetfix$disableGlow(BlockPos key, Vec3 at, long gameTime,
                                           float time, float power, CallbackInfo ci) {
        ci.cancel();
    }
}
