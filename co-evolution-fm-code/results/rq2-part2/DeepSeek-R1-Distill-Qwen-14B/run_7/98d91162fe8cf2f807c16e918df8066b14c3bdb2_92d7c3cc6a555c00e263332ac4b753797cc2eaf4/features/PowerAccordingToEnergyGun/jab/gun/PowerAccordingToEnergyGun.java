package jab.gun;

import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {
    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    protected void fire() {
        double energyRatio = bot.botInfo.energy / bot.botInfo.maxEnergy;
        gunPower = Math.min(1.0, Math.max(0.0, energyRatio * 2.0));
    }
}