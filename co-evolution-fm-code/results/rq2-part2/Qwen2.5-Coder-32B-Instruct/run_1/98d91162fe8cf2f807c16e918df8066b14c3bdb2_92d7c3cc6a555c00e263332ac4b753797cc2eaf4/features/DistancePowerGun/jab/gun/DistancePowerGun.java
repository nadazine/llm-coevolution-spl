package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(Gun gun) {
        super(gun);
    }

    @Override
    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = Math.max(1.0, 300 / enemy.distance);
            bot.setFire(power);
        }
    }
}