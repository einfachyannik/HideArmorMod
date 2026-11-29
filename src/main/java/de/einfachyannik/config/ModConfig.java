package de.einfachyannik.config;

import de.einfachyannik.Hidearmormod;
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.autogen.*;
import dev.isxander.yacl3.config.v2.api.autogen.Boolean;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screens.Screen;
import org.jetbrains.annotations.Nullable;

import java.awt.*;
import java.nio.file.Path;

public class ModConfig {
    public static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("hidearmormod.json");

    public static final ConfigClassHandler<ModConfig> HANDLER = ConfigClassHandler.createBuilder(ModConfig.class)
            .id(Hidearmormod.id("config"))
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .setPath(CONFIG_PATH)
                    .build())
            .build();

    @SerialEntry
    @AutoGen(category = "messages", group = "messages")
    @Boolean(colored = true)
    public boolean show_message = true;

    @SerialEntry
    @AutoGen(category = "messages", group = "messages")
    @EnumCycler
    public MessageType messageType = MessageType.ACTION_BAR;

    @SerialEntry
    @AutoGen(category = "messages", group = "messages")
    @StringField
    public String prefix = "Armor";

    @SerialEntry
    @AutoGen(category = "messages", group = "messages")
    @StringField
    public String visible = "Visible";

    @SerialEntry
    @AutoGen(category = "messages", group = "messages")
    @StringField
    public String hidden = "Hidden";

    @SerialEntry
    @AutoGen(category = "appearance", group = "appearance")
    @Boolean(colored = true)
    public boolean colored_message = true;

    @SerialEntry
    @AutoGen(category = "appearance", group = "appearance")
    @ColorField
    public Color color_prefix = new Color(255, 170, 0);

    @SerialEntry
    @AutoGen(category = "appearance", group = "appearance")
    @ColorField
    public Color color_visible = new Color(85, 255, 85);

    @SerialEntry
    @AutoGen(category = "appearance", group = "appearance")
    @ColorField
    public Color color_hidden = new Color(255, 85, 85);

    @SerialEntry
    @AutoGen(category = "visibility", group = "visibility")
    @Boolean(colored = true)
    public boolean hide_armor = false;

    @SerialEntry
    @AutoGen(category = "visibility", group = "visibility")
    @EnumCycler
    public VisibilityType type = VisibilityType.EVERYONE;

    @SerialEntry
    @AutoGen(category = "visibility", group = "visibility")
    @Boolean(colored = true)
    public boolean should_toggle_mobs = false;

    @SerialEntry
    @AutoGen(category = "visibility", group = "visibility")
    @Boolean(colored = true)
    public boolean toggle_helmet = true;

    @SerialEntry
    @AutoGen(category = "visibility", group = "visibility")
    @Boolean(colored = true)
    public boolean toggle_chestplate = true;

    @SerialEntry
    @AutoGen(category = "visibility", group = "visibility")
    @Boolean(colored = true)
    public boolean toggle_leggings = true;

    @SerialEntry
    @AutoGen(category = "visibility", group = "visibility")
    @Boolean(colored = true)
    public boolean toggle_boots = true;

    public static Screen createScreen(@Nullable Screen parent) {
        return HANDLER.generateGui().generateScreen(parent);
    }
    public Screen createConfigScreen(Screen parent) {
        if (FabricLoader.getInstance().isModLoaded("yet_another_config_lib_v3")) {
            return createScreen(parent);
        }
        return null;
    }
}