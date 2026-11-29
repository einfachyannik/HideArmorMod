package de.einfachyannik.mixin;

import de.einfachyannik.ext.AvatarRenderStateExt;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AvatarRenderState.class)
public class AvatarRenderStateMixin implements AvatarRenderStateExt {
    private Entity entity;

    @Override
    public void setPlayer(Entity player) {
        entity = player;
    }

    @Override
    public Entity getPlayer() {
        return entity;
    }
}
