package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {
    private static final double ENERGY_THRESHOLD = 30;

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        if (bot.energy > ENERGY_THRESHOLD) {
            bot.fire(100);
        } else {
            bot.fire(50);
        }
    }
}