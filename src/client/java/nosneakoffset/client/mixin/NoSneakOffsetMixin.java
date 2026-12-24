package nosneakoffset.client.mixin;

import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.phys.Vec3;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AvatarRenderer.class)
abstract class NoSneakOffsetMixin {

    @Inject(
        method = "getRenderOffset",
        at = @At("HEAD"),
        cancellable = true
    )
    private void nosneakoffset$removeSneakRenderOffset(
            AvatarRenderState state,
            CallbackInfoReturnable<Vec3> cir
    ) {
        cir.setReturnValue(Vec3.ZERO);
    }
}
