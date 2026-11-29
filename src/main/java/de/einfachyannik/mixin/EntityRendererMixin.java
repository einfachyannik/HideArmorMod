package de.einfachyannik.mixin;

import de.einfachyannik.ext.AvatarRenderStateExt;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class EntityRendererMixin {

    @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    private <T extends Entity, S extends EntityRenderState> void extractRenderState(T entity, S state, float partialTicks, CallbackInfo ci) {
        if (state instanceof AvatarRenderState){
            ((AvatarRenderStateExt) state).setPlayer(entity);
        }
    }

}
