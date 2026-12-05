package jab.gun;

import jab.module.Gun;

public class MinimumPowerGun extends Gun {
    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    protected void fire() {
        double minPower = 0.2;
        gunPower = Math.min(minPower, Math.max(0.0, minPower));
    }
}