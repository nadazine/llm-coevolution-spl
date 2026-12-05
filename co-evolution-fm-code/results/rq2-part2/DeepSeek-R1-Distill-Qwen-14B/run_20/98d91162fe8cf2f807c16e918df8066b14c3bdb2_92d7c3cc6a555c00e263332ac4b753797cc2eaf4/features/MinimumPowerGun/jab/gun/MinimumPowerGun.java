package jab.gun;

import jab.module.Module;

public class MinimumPowerGun extends Gun {
    private double minPower = 0.1;

    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        bot.gun.setPower(Math.max(minPower, bot.gun.getPower()));
        super.fire();
    }
}