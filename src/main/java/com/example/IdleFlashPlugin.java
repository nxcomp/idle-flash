package com.example;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.events.AnimationChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.InteractingChanged;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@Slf4j
@PluginDescriptor(
        name = "Idle Flash",
        description = "Flashes the screen red when your character goes idle",
        tags = {"idle", "afk", "notifier", "flash"}
)
public class IdleFlashPlugin extends Plugin {

    @Inject private Client client;
    @Inject private OverlayManager overlayManager;
    @Inject private IdleFlashOverlay overlay;
    @Inject private IdleFlashConfig config;

    private int lastActiveTick = 0;
    private int currentTick = 0;
    private boolean flashing = false;

    @Provides
    IdleFlashConfig provideConfig(ConfigManager cm) {
        return cm.getConfig(IdleFlashConfig.class);
    }

    @Override
    protected void startUp() {
        overlayManager.add(overlay);
        lastActiveTick = 0;
        currentTick = 0;
        flashing = false;
    }

    @Override
    protected void shutDown() {
        overlayManager.remove(overlay);
        flashing = false;
    }

    @Subscribe
    public void onGameTick(GameTick event) {
        if (client.getGameState() != GameState.LOGGED_IN
                || client.getLocalPlayer() == null) {
            return;
        }

        currentTick++;

        boolean animating = client.getLocalPlayer().getAnimation() != -1;
        boolean interacting = client.getLocalPlayer().getInteracting() != null;

        if (animating || interacting) {
            lastActiveTick = currentTick;
            flashing = false;
        } else if (currentTick - lastActiveTick >= config.idleThresholdTicks()) {
            flashing = true;
        }
    }

    @Subscribe
    public void onAnimationChanged(AnimationChanged event) {
        if (event.getActor() == client.getLocalPlayer()
                && event.getActor().getAnimation() != -1) {
            lastActiveTick = currentTick;
            flashing = false;
        }
    }

    @Subscribe
    public void onInteractingChanged(InteractingChanged event) {
        if (event.getSource() == client.getLocalPlayer()
                && event.getTarget() != null) {
            lastActiveTick = currentTick;
            flashing = false;
        }
    }

    public boolean isFlashing() {
        return flashing;
    }
}