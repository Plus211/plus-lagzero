package com.plus.lagzero.mixin;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {

    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true, require = 0)
    private void pluslagzero$cull(Entity entity, Frustum frustum, double camX, double camY, double camZ,
                                  CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof Player) {
            return;
        }
        double d = entity.distanceToSqr(camX, camY, camZ);
        if ((entity instanceof ItemEntity || entity instanceof ExperienceOrb) && d > 24.0 * 24.0) {
            cir.setReturnValue(false);
        } else if (entity instanceof LivingEntity && d > 64.0 * 64.0) {
            cir.setReturnValue(false);
        }
    }
}
