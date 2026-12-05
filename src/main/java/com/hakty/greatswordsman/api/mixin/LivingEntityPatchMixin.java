package com.hakty.greatswordsman.api.mixin;

import com.hakty.greatswordsman.api.MirroredAttackAnimation;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.api.animation.AnimationPlayer;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

@Mixin(LivingEntityPatch.class)
public abstract class LivingEntityPatchMixin {

    @Inject(
            method = "getParentJointOfHand(Lnet/minecraft/world/InteractionHand;)Lyesman/epicfight/api/animation/Joint;",
            at = @At("RETURN"),
            cancellable = true,
            remap = false
    )
    private void greatswordsman$mirrorGrip(InteractionHand hand,
                                           CallbackInfoReturnable<Joint> cir) {
        if (hand != InteractionHand.MAIN_HAND) return;

        LivingEntityPatch<?> patch = (LivingEntityPatch<?>) (Object) this;
        AnimationPlayer player = patch.getAnimator().getPlayerFor(null);
        if (player == null || player.isEmpty()) return;

        if (!(player.getAnimation().get() instanceof MirroredAttackAnimation)) return;

        Joint left = patch.getArmature().searchJointByName("Tool_L");
        if (left != null) cir.setReturnValue(left);
    }
}