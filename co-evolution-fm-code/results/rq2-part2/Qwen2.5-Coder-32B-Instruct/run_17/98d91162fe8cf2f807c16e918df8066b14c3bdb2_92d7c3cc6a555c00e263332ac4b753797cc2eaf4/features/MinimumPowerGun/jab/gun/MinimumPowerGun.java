package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        bot.setFire(0.1); // Always fire with the minimum power
    }
}