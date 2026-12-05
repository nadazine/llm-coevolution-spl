package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class DistancePowerGun extends Gun {
    private static final double MAX_POWER = 100;

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = 1.0 - (enemy.distance / bot.width); // Power decreases with distance
            bot.setFire(power);
        }
    }
}