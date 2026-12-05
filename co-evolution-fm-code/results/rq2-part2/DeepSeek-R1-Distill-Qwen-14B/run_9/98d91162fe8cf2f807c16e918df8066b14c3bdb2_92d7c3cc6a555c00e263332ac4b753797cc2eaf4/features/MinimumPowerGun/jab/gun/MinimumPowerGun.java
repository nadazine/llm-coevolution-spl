package jab.gun;

import jab.module.Gun;

public class MinimumPowerGun extends Gun {
    @Override
    public void fire() {
        bot.setGunPower(0.2);
        bot.fire();
    }
}