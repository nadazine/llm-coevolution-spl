package jab.gun;

import jab.module.Gun;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(Gun gun) {
        super(gun);
    }

    @Override
    public void fire() {
        bot.setFire(1);
    }
}