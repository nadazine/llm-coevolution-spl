package jab.gun;

import jab.module.Gun;

public class MinimumPowerGun extends Gun {
    private static final double MIN_POWER = 5;

    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        bot.fire(MIN_POWER);
    }
}