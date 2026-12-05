package jab.gun;

import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Gun gun) {
        super(gun);
    }

    @Override
    public void fire() {
        double power = Math.min(3, bot.getEnergy() / 10);
        bot.setFire(power);
    }
}