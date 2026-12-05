package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class MinimumPowerGun extends Gun {
    public MinimumPowerGun(Module module) {
        super(module);
    }

    public void fire() {
        module.setGunPower(1);
        module.fire();
    }
}