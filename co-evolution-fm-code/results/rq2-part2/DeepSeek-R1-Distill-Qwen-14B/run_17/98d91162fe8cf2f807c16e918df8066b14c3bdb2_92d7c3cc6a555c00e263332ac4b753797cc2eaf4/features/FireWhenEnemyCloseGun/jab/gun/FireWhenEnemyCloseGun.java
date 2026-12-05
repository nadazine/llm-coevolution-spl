package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {
    private double minDistance = 100;

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.bulletInfo != null && bot.bulletInfo.energy > 0 && bot.enemy != null && bot.position.distance(bot.enemy.position) < minDistance) {
            super.fire();
        }
    }
}