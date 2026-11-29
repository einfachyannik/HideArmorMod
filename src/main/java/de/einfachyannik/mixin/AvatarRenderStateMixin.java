package de.einfachyannik.mixin;

import de.einfachyannik.ext.AvatarRenderStateExt;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(PlayerEntityRenderState.class)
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
