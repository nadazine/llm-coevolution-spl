package jab.gun;

import jab.module.Gun;

public class MaximumPowerGun extends Gun {
    public MaximumPowerGun(Module bot) {
        super(bot);
    }

    protected void fire() {
        gunPower = 1.0;
    }
}