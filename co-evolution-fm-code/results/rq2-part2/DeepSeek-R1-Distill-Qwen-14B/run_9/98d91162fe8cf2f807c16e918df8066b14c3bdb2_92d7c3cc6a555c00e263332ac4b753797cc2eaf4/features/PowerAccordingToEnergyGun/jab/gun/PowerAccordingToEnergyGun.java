package jab.gun;

import jab.module.Gun;
import robocode.*;

public class PowerAccordingToEnergyGun extends Gun {
    @Override
    public void fire() {
        double energyRatio = bot.getEnergy() / bot.getMaxEnergy();
        double power = Math.min(1.0, Math.max(0.5, energyRatio));
        bot.setGunPower(power);
        bot.fire();
    }
}