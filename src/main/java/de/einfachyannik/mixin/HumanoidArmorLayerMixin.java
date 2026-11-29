package de.einfachyannik.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import de.einfachyannik.config.ModConfig;
import de.einfachyannik.config.VisibilityType;
import de.einfachyannik.ext.AvatarRenderStateExt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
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
        ModConfig config = ModConfig.HANDLER.instance();
        if (!config.hide_armor) {
            return;
        }

        LocalPlayer player = Minecraft.getInstance().player;
        if (!config.should_toggle_mobs && (player == null || !player.getType().equals(state.entityType))) {
            return;
        }

        if (shouldCancelRender(config, player, slot, state)) {
            ci.cancel();
        }
    }

    @Unique
    private boolean shouldCancelRender(ModConfig config, Player player, EquipmentSlot slot, HumanoidRenderState state) {
        if (config.type == VisibilityType.PLAYER) {
            if (player == null || ((AvatarRenderStateExt) state).getPlayer() != player) {
                return false;
            }
        }

        return switch (slot) {
            case HEAD -> config.toggle_helmet;
            case CHEST -> config.toggle_chestplate;
            case LEGS -> config.toggle_leggings;
            case FEET -> config.toggle_boots;
            default -> false;
        };
    }

}
