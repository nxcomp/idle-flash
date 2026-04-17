package com.example;

import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;

public class IdleFlashOverlay extends Overlay {

    private final Client client;
    private final IdleFlashPlugin plugin;
    private final IdleFlashConfig config;

    @Inject
    IdleFlashOverlay(Client client, IdleFlashPlugin plugin, IdleFlashConfig config) {
        this.client = client;
        this.plugin = plugin;
        this.config = config;
        setPosition(OverlayPosition.DYNAMIC);
        setLayer(OverlayLayer.ABOVE_WIDGETS);
    }

    @Override
    public Dimension render(Graphics2D graphics) {
        if (!plugin.isFlashing()) return null;

        long now = System.currentTimeMillis();
        boolean on = (now / config.flashSpeedMs()) % 2 == 0;
        if (!on) return null;

        graphics.setColor(config.flashColor());
        graphics.fillRect(0, 0,
                client.getCanvas().getWidth(),
                client.getCanvas().getHeight());
        return null;
    }
}