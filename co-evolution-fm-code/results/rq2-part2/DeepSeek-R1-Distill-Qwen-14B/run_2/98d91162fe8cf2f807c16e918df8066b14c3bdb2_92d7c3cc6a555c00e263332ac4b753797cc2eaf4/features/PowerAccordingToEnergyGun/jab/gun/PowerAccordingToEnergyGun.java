package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;

public class PowerAccordingToEnergyGun extends Gun {
    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double energy = bot.energy;
        // Implement power based on energy
    }
}