package jab.gun;

import jab.module.Gun;
import robocode.*;

public class DistancePowerGun extends Gun {
    @Override
    public void fire() {
        double distance = getDistance(enemyBot);
        double power = Math.min(1.0, Math.max(0.2, (distance / 2000.0)));
        bot.setGunPower(power);
        bot.fire();
    }
}