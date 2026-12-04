package xiabi.jetfix.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Replaces the original JetFlame.render() (custom translucent flame mesh +
 * Veil dynamic light) with vanilla torch particles (FLAME + SMOKE).
 */
@Mixin(targets = "dev.letitwalk.client.JetFlame", remap = false)
public class JetFlameMixin {

    @Inject(
        method = "render(Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V",
        at = @At("HEAD"),
        cancellable = true,
        remap = false
    )
    private static void jetfix$torchParticles(BlockEntity be, Vec3 nozzle, Vec3 axis,
                                              float partialTick, PoseStack ps,
                                              MultiBufferSource buffers, CallbackInfo ci) {
        Level level = be.getLevel();
        if (level != null) {
            RandomSource random = level.random;
            if (random.nextInt(2) == 0) {
                level.addParticle(ParticleTypes.FLAME,
                        nozzle.x, nozzle.y, nozzle.z,
                        axis.x * 0.05, axis.y * 0.05, axis.z * 0.05);
            }
            if (random.nextInt(3) == 0) {
                level.addParticle(ParticleTypes.SMOKE,
                        nozzle.x, nozzle.y, nozzle.z,
                        axis.x * 0.03, axis.y * 0.03, axis.z * 0.03);
            }
        }
        ci.cancel();
    }
}
