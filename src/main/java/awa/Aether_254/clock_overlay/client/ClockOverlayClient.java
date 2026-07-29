package awa.Aether_254.clock_overlay.client;

import awa.Aether_254.clock_overlay.ClockOverlayConfig;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.common.NeoForge;

public final class ClockOverlayClient {
    private ClockOverlayClient() {
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener(ClockOverlayClient::render);
    }

    private static void render(RenderGuiEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        ClockOverlayConfig.Data config = ClockOverlayConfig.get();
        if (!config.enabled || minecraft.player == null || minecraft.level == null || minecraft.options.hideGui)
            return;
        if (config.requireClock && !minecraft.player.getInventory().contains(Items.CLOCK.getDefaultInstance()))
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
        int x = (event.getGuiGraphics().guiWidth() - minecraft.font.width(text)) / 2 + config.xOffset;
        event.getGuiGraphics().drawString(minecraft.font, text, x, config.y, 0xFFFFFFFF, config.shadow);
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
