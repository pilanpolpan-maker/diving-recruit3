package com.example.recruitsdiving.mixin;

import com.example.recruitsdiving.DivingUtils;
import com.talhanation.recruits.entities.AbstractRecruitEntity;
import com.talhanation.recruits.pathfinding.AsyncGroundPathNavigation;
import com.talhanation.recruits.pathfinding.AsyncWaterBoundPathNavigation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractRecruitEntity.class)
public abstract class AbstractRecruitEntityMixin extends TamableAnimal {

    @Unique
    private PathNavigation recruitsdiving$waterNav;
    @Unique
    private PathNavigation recruitsdiving$groundNav;

    protected AbstractRecruitEntityMixin(EntityType<? extends TamableAnimal> type, Level level) {
        super(type, level);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        AbstractRecruitEntity self = (AbstractRecruitEntity) (Object) this;
        if (self.level().isClientSide) return;

        if (recruitsdiving$waterNav == null) {
            recruitsdiving$waterNav = new AsyncWaterBoundPathNavigation(self, self.level());
        }
        if (recruitsdiving$groundNav == null) {
            recruitsdiving$groundNav = new AsyncGroundPathNavigation(self, self.level());
        }

        if (DivingUtils.shouldWalkUnderwater(self)) {
            if (self.getNavigation() != recruitsdiving$groundNav) {
                self.setNavigation(recruitsdiving$groundNav);
            }
            self.setPathfindingMalus(PathType.WATER, 0.0F);
            self.setPathfindingMalus(PathType.WATER_BORDER, 0.0F);
            self.setAirSupply(self.getMaxAirSupply());

            if (self.isInWater()) {
                Vec3 delta = self.getDeltaMovement();
                if (delta.y > 0) {
                    self.setDeltaMovement(delta.x, -0.08D, delta.z);
                } else {
                    self.setDeltaMovement(delta.x, delta.y - 0.04D, delta.z);
                }
            }
        } else if (DivingUtils.shouldSwimLikeDrowned(self)) {
            if (self.isInWater()) {
                if (self.getNavigation() != recruitsdiving$waterNav) {
                    self.setNavigation(recruitsdiving$waterNav);
                }
                self.setPathfindingMalus(PathType.WATER, 0.0F);
                self.setAirSupply(self.getMaxAirSupply());
                self.setSwimming(true);
            } else {
                if (self.getNavigation() != recruitsdiving$groundNav) {
                    self.setNavigation(recruitsdiving$groundNav);
                }
                self.setSwimming(false);
            }
        } else {
            if (self.getNavigation() != recruitsdiving$groundNav) {
                self.setNavigation(recruitsdiving$groundNav);
            }
            self.setPathfindingMalus(PathType.WATER, 8.0F);
        }
    }

    @Override
    public boolean isPushedByFluid() {
        if (DivingUtils.shouldWalkUnderwater(this)) {
            return false;
        }
        return super.isPushedByFluid();
    }
}
