package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        double power = Math.min(3, bot.getEnergy() / 10); // Calculate power based on bot energy
        bot.setFire(power);
    }
}