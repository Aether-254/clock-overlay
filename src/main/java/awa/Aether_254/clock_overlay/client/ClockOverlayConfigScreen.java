package awa.Aether_254.clock_overlay.client;

import awa.Aether_254.clock_overlay.ClockOverlayConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public final class ClockOverlayConfigScreen {
    private ClockOverlayConfigScreen() {
    }

    public static void register(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (mod, parent) -> create(parent));
    }

    private static Screen create(Screen parent) {
        ClockOverlayConfig.Data config = ClockOverlayConfig.get();
        ConfigBuilder builder = ConfigBuilder.create().setParentScreen(parent)
            .setTitle(Component.literal("Clock Overlay"));
        ConfigCategory category = builder.getOrCreateCategory(Component.literal("Overlay"));
        ConfigEntryBuilder entries = builder.entryBuilder();
        category.addEntry(entries.startBooleanToggle(Component.literal("Enabled"), config.enabled)
            .setDefaultValue(true).setSaveConsumer(value -> config.enabled = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("Require clock in inventory"),
                config.requireClock).setDefaultValue(true)
            .setSaveConsumer(value -> config.requireClock = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("24-hour time"), config.twentyFourHour)
            .setDefaultValue(true).setSaveConsumer(value -> config.twentyFourHour = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("Show day phase"), config.showDayPhase)
            .setDefaultValue(true).setSaveConsumer(value -> config.showDayPhase = value).build());
        category.addEntry(entries.startIntField(Component.literal("Horizontal offset"), config.xOffset)
            .setDefaultValue(0).setMin(-10000).setMax(10000)
            .setSaveConsumer(value -> config.xOffset = value).build());
        category.addEntry(entries.startIntField(Component.literal("Y"), config.y).setDefaultValue(20)
            .setMin(0).setMax(10000).setSaveConsumer(value -> config.y = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("Text shadow"), config.shadow)
            .setDefaultValue(true).setSaveConsumer(value -> config.shadow = value).build());
        builder.setSavingRunnable(ClockOverlayConfig::save);
        return builder.build();
    }
}
