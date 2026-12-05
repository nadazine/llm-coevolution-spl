package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Implementation for FireWhenEnemyCloseGun
        // Fire when enemy is within a certain distance
        // For brevity, placeholder code is shown here
        if (bot.closestEnemy != null && bot.distanceToEnemy < 50) {
            bot.fireBullet(360);
        }
    }

}