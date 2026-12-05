package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class DistancePowerGun extends Gun {
    public DistancePowerGun(Module module) {
        super(module);
    }

    public void fire() {
        double maxPower = module.gunPower;
        double minPower = maxPower * 0.5;
        double power = minPower + (maxPower - minPower) * module.radar.getSeenEnemyDistanceRatio();
        module.setGunPower(power);
        module.fire();
    }
}