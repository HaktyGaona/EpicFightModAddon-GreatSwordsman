package com.hakty.greatswordsman.api;

import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.types.ComboAttackAnimation;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.client.animation.property.ClientAnimationProperties;
import yesman.epicfight.api.client.animation.property.JointMaskEntry;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

import java.util.Optional;

public class MirroredAttackAnimation extends ComboAttackAnimation {

    public MirroredAttackAnimation(float transitionTime, AnimationManager.AnimationAccessor<? extends MirroredAttackAnimation> accessor, AssetAccessor<? extends Armature> armature, Phase... phases) {
        super(transitionTime, accessor, armature, phases);
    }

    @Override
    public Optional<JointMaskEntry> getJointMaskEntry(LivingEntityPatch<?> entitypatch, boolean useCurrentMotion) {
        Optional<JointMaskEntry> own = this.getProperty(ClientAnimationProperties.JOINT_MASK);
        return own.isPresent() ? own : super.getJointMaskEntry(entitypatch, useCurrentMotion).map(JointMaskEntry::mirror);
    }
}