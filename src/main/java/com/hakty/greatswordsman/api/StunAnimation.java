package com.hakty.greatswordsman.api;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.ActionAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

public class StunAnimation extends ActionAnimation {

    public StunAnimation(float transitionTime, AnimationManager.AnimationAccessor<? extends ActionAnimation> accessor, AssetAccessor<? extends Armature> armture) {
        super(transitionTime, accessor, armture);
        this.configureStunState(0.25F);
    }
    public StunAnimation(float transitionTime, float stunTime, AnimationManager.AnimationAccessor<? extends ActionAnimation> accessor, AssetAccessor<? extends Armature> armature) {
        super(transitionTime, stunTime, accessor, armature);
        this.configureStunState(stunTime);
    }
    public StunAnimation(float transitionTime, float stunTime, String path, AssetAccessor<? extends Armature> armature) {
        super(transitionTime, stunTime, path, armature);
        this.configureStunState(stunTime);
    }

    private void configureStunState(float skillLockTime) {
        this.stateSpectrumBlueprint.clear().newTimePair(0.0F, skillLockTime)
                .addState(EntityState.SKILL_EXECUTABLE, false)
                .newTimePair(0.0F, Float.MAX_VALUE).addState(EntityState.HURT_LEVEL, 1)
                .addState(EntityState.COMBO_ATTACKS_DOABLE, false)
                .addState(EntityState.MOVEMENT_LOCKED, true)
                .addState(EntityState.TURNING_LOCKED, true)
                .addState(EntityState.UPDATE_LIVING_MOTION, false)
                .addState(EntityState.INACTION, true);
        this.addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true);
    }

    @Override
    public void tick(LivingEntityPatch<?> entitypatch) {
        LivingEntity original = entitypatch.getOriginal();
        Vec3 delta = original.getDeltaMovement();
        original.setDeltaMovement(0.0D ,delta.y(), 0.0D);
        super.tick(entitypatch);
    }

    @Override
    public void linkTick(LivingEntityPatch<?> entitypatch, AssetAccessor<? extends DynamicAnimation> linkAnimation) {
        LivingEntity original = entitypatch.getOriginal();
        Vec3 delta = original.getDeltaMovement();
        original.setDeltaMovement(0.0D ,delta.y(), 0.0D);
        super.linkTick(entitypatch, linkAnimation);
    }
}
