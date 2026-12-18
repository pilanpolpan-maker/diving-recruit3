package com.example.recruitsdiving.mixin;

import com.example.recruitsdiving.DivingUtils;
import com.talhanation.recruits.entities.AbstractRecruitEntity;
import com.talhanation.recruits.entities.ai.RecruitFloatGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = RecruitFloatGoal.class, remap = false)
public class RecruitFloatGoalMixin {

    @Inject(method = "canUse", at = @At("HEAD"), cancellable = true)
    private void onCanUse(CallbackInfoReturnable<Boolean> cir) {
        try {
            var field = RecruitFloatGoal.class.getDeclaredField("recruit");
            field.setAccessible(true);
            AbstractRecruitEntity recruit = (AbstractRecruitEntity) field.get(this);
            if (recruit != null && DivingUtils.hasDivingGear(recruit)) {
                cir.setReturnValue(false);
            }
        } catch (NoSuchFieldException | IllegalAccessException ignored) {
        }
    }
}
