package awa.Aether_254.clock_overlay;

import awa.Aether_254.clock_overlay.client.ClockOverlayClient;
import awa.Aether_254.clock_overlay.client.ClockOverlayConfigScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.bus.api.IEventBus;

@Mod(ClockOverlay.MOD_ID)
public final class ClockOverlay {
    public static final String MOD_ID = "clock_overlay";

    public ClockOverlay(IEventBus modBus, ModContainer container) {
        ClockOverlayConfig.load();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClockOverlayConfigScreen.register(container);
            ClockOverlayClient.register(modBus);
        }
    }
}
