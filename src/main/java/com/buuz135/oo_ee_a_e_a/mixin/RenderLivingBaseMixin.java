package com.buuz135.oo_ee_a_e_a.mixin;

import com.buuz135.oo_ee_a_e_a.Oo_ee_a_e_a;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityOcelot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderLivingBase.class)
public class RenderLivingBaseMixin {
    @Inject(method = "applyRotations", at = @At("HEAD"))
    public <T extends EntityLivingBase> void setupRotationMixin(T entityLiving, float ageInTicks, float rotationYaw, float partialTicks, CallbackInfo ci) {
        if (entityLiving instanceof EntityOcelot) {
            Oo_ee_a_e_a.rotateCat(entityLiving, partialTicks);
        }
    }
}
