package jab.gun;

import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Gun bot) {
        super(bot);
    }

    @Override
    public void fire() {
        if (bot.enemy != null) {
            double power = Math.min(bot.getEnergy(), 3);
            bot.setFireBullet(power);
        }
    }
}