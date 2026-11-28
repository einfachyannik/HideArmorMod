package de.einfachyannik;

import com.mojang.blaze3d.platform.InputConstants;
import de.einfachyannik.config.MessageType;
import de.einfachyannik.config.ModConfig;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hidearmormod implements ModInitializer {
	public static final String MOD_ID = "hidearmormod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static KeyMapping hideArmorKeyBinding;

	@Override
	public void onInitialize() {
		LOGGER.info("The Rabbit was always right");

		hideArmorKeyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.hidearmormod.toggle_armor",
				InputConstants.Type.KEYBOARD,
				InputConstants.KEY_H,
				KeyMapping.Category.register(id("general"))
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (hideArmorKeyBinding.consumeClick()) {
				ModConfig.HANDLER.instance().hide_armor = !ModConfig.HANDLER.instance().hide_armor;
				ModConfig.HANDLER.save();
				if (ModConfig.HANDLER.instance().show_message){
					if (ModConfig.HANDLER.instance().colored_message){
						if (ModConfig.HANDLER.instance().messageType == MessageType.ACTION_BAR) {
							client.player.sendOverlayMessage(Component.literal(ModConfig.HANDLER.instance().prefix).append(": ").withColor(ModConfig.HANDLER.instance().color_prefix.getRGB()).append(Component.literal(ModConfig.HANDLER.instance().hide_armor ? ModConfig.HANDLER.instance().hidden : ModConfig.HANDLER.instance().visible).withColor(ModConfig.HANDLER.instance().hide_armor ? ModConfig.HANDLER.instance().color_hidden.getRGB() : ModConfig.HANDLER.instance().color_visible.getRGB())));
						}else {
							client.player.sendSystemMessage(Component.literal(ModConfig.HANDLER.instance().prefix).append(": ").withColor(ModConfig.HANDLER.instance().color_prefix.getRGB()).append(Component.literal(ModConfig.HANDLER.instance().hide_armor ? ModConfig.HANDLER.instance().hidden : ModConfig.HANDLER.instance().visible).withColor(ModConfig.HANDLER.instance().hide_armor ? ModConfig.HANDLER.instance().color_hidden.getRGB() : ModConfig.HANDLER.instance().color_visible.getRGB())));
						}
					}else {
						if (ModConfig.HANDLER.instance().messageType == MessageType.ACTION_BAR) {
							client.player.sendOverlayMessage(Component.literal(ModConfig.HANDLER.instance().prefix).append(": ").append(Component.literal(ModConfig.HANDLER.instance().hide_armor ? ModConfig.HANDLER.instance().hidden : ModConfig.HANDLER.instance().visible)));
						}else {
							client.player.sendSystemMessage(Component.literal(ModConfig.HANDLER.instance().prefix).append(": ").append(Component.literal(ModConfig.HANDLER.instance().hide_armor ? ModConfig.HANDLER.instance().hidden : ModConfig.HANDLER.instance().visible)));
						}
					}
				}
			}
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
