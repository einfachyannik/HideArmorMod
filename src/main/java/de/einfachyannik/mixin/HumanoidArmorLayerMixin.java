package de.einfachyannik.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import de.einfachyannik.config.ModConfig;
import de.einfachyannik.config.VisibilityType;
import de.einfachyannik.ext.AvatarRenderStateExt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidArmorLayer.class)
public class HumanoidArmorLayerMixin {

    @Inject(method = "renderArmorPiece", at = @At("HEAD"), cancellable = true)
    private void onRenderArmor(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, ItemStack itemStack, EquipmentSlot slot, int lightCoords, HumanoidRenderState state, CallbackInfo ci){
        if (!ModConfig.HANDLER.instance().should_toggle_mobs && !(state.entityType.equals(Minecraft.getInstance().player.getType()))){
            return;
        }
        if (!ModConfig.HANDLER.instance().hide_armor || !shouldCancelRender(slot, state)) {
            return;
        }

        ci.cancel();
    }

    @Unique
    private boolean shouldCancelRender(EquipmentSlot slot, HumanoidRenderState bipedEntityRenderState) {
        if (ModConfig.HANDLER.instance().type == VisibilityType.PLAYER) {
            if (((AvatarRenderStateExt)bipedEntityRenderState).getPlayer() != Minecraft.getInstance().player) {
                return false;
            }
        }

        return switch (slot) {
            case HEAD -> ModConfig.HANDLER.instance().toggle_helmet;
            case CHEST -> ModConfig.HANDLER.instance().toggle_chestplate;
            case LEGS -> ModConfig.HANDLER.instance().toggle_leggings;
            case FEET -> ModConfig.HANDLER.instance().toggle_boots;
            default -> false;
        };
    }

}
