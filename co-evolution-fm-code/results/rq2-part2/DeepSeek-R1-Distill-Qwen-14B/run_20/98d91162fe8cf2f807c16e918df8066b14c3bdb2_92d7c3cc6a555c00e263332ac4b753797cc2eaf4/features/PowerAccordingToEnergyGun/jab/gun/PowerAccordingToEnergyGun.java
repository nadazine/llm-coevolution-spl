package jab.gun;

import jab.module.Module;

public class PowerAccordingToEnergyGun extends Gun {
    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double power = bot.power / 100;
        // Set power based on current bot energy
        bot.gun.setPower(power);
        super.fire();
    }
}