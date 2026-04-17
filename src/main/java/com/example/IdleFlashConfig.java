package com.example;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("idleflash")
public interface IdleFlashConfig extends Config {

    @ConfigItem(
            keyName = "idleThresholdTicks",
            name = "Idle threshold (ticks)",
            description = "How many game ticks of no action before flashing. 1 tick = 0.6 seconds."
    )
    default int idleThresholdTicks() { return 5; }

    @Alpha
    @ConfigItem(
            keyName = "flashColor",
            name = "Flash color",
            description = "Color of the idle flash overlay"
    )
    default Color flashColor() { return new Color(255, 0, 0, 120); }

    @ConfigItem(
            keyName = "flashSpeedMs",
            name = "Flash speed (ms)",
            description = "How fast the flash pulses in milliseconds"
    )
    default int flashSpeedMs() { return 500; }
}