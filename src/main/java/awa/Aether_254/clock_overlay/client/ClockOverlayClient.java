package awa.Aether_254.clock_overlay.client;

import awa.Aether_254.clock_overlay.ClockOverlayConfig;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

public final class ClockOverlayClient {
    private ClockOverlayClient() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener(ClockOverlayClient::registerLayer);
    }

    private static void registerLayer(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ResourceLocation.fromNamespaceAndPath("clock_overlay", "overlay"),
            ClockOverlayClient::render);
    }

    private static void render(GuiGraphics graphics, DeltaTracker delta) {
        Minecraft minecraft = Minecraft.getInstance();
        ClockOverlayConfig.Data config = ClockOverlayConfig.get();
        if (!config.enabled || minecraft.player == null || minecraft.level == null || minecraft.options.hideGui)
            return;
        if (config.requireClock && minecraft.player.getInventory().items.stream().noneMatch(stack -> stack.is(Items.CLOCK)))
            return;

        long dayTick = Math.floorMod(minecraft.level.getDayTime(), 24000L);
        int totalMinutes = (int) (((dayTick + 6000L) % 24000L) * 1440L / 24000L);
        int hour = totalMinutes / 60;
        int minute = totalMinutes % 60;
        String text;
        if (config.twentyFourHour) {
            text = String.format(Locale.ROOT, "%02d:%02d", hour, minute);
        } else {
            text = String.format(Locale.ROOT, "%d:%02d %s", hour % 12 == 0 ? 12 : hour % 12,
                minute, hour < 12 ? "AM" : "PM");
        }
        if (config.showDayPhase)
            text = phase(hour) + " " + text;
        int x = (graphics.guiWidth() - minecraft.font.width(text)) / 2 + config.xOffset;
        graphics.drawString(minecraft.font, text, x, config.y, 0xFFFFFFFF, config.shadow);
    }

    private static String phase(int hour) {
        if (hour >= 5 && hour < 7)
            return "日出";
        if (hour >= 7 && hour < 18)
            return "白天";
        if (hour >= 18 && hour < 20)
            return "日落";
        return "夜晚";
    }
}
