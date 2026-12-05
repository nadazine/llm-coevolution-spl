package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class DistancePowerGun extends Gun {
    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.bulletInfo != null && bot.bulletInfo.energy > 0) {
            bot.bulletInfo.distance = bot.position.distance(bot.enemy.position);
            bot.bulletInfo.power = (int)(100 * bot.bulletInfo.distance / bot.bulletInfo.maxDistance);
            super.fire();
        }
    }
}