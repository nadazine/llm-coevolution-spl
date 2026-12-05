package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(Gun bot) {
        super(bot);
    }

    @Override
    public void fire() {
        if (bot.enemy != null) {
            double power = Math.max(1, 3 - bot.enemy.distance / 100);
            bot.setFireBullet(power);
        }
    }
}