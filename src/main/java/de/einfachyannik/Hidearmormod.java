package de.einfachyannik;

import com.mojang.blaze3d.platform.InputConstants;
import de.einfachyannik.config.MessageType;
import de.einfachyannik.config.ModConfig;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hidearmormod implements ModInitializer {
	public static final String MOD_ID = "HideArmorMod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static KeyMapping toggleArmorKeyBinding;

	@Override
	public void onInitialize() {
		LOGGER.info("The Rabbit was always right");

		ModConfig.HANDLER.load();

		toggleArmorKeyBinding = registerToggleArmorKeyBinding();
		ClientTickEvents.END_CLIENT_TICK.register(this::onEndClientTick);
	}

	private KeyMapping registerToggleArmorKeyBinding() {
		return KeyBindingHelper.registerKeyBinding(new KeyMapping(
				"key.hidearmormod.toggle_armor",
				InputConstants.Type.KEYSYM,
				InputConstants.KEY_H,
				KeyMapping.Category.register(id("general"))
		));
	}

	private void onEndClientTick(Minecraft client) {
		while (toggleArmorKeyBinding.consumeClick()) {
			toggleArmorVisibility(client);
		}
	}

	private void toggleArmorVisibility(Minecraft client) {
		ModConfig config = ModConfig.HANDLER.instance();
		config.hide_armor = !config.hide_armor;
		ModConfig.HANDLER.save();

		if (!config.show_message || client.player == null) {
			return;
		}

		Component message = buildStatusMessage(config);
		if (config.messageType == MessageType.ACTION_BAR) {
			client.player.displayClientMessage(message, true);
		} else {
			client.player.displayClientMessage(message, false);
		}
	}

	private Component buildStatusMessage(ModConfig config) {
		boolean hidden = config.hide_armor;
		String statusText = hidden ? config.hidden : config.visible;

		MutableComponent prefix = Component.literal(config.prefix).append(": ");
		MutableComponent status = Component.literal(statusText);

		if (config.colored_message) {
			int statusColor = (hidden ? config.color_hidden : config.color_visible).getRGB();
			prefix = prefix.withColor(config.color_prefix.getRGB());
			status = status.withColor(statusColor);
		}

		return prefix.append(status);
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID.toLowerCase(), path);
	}
}
