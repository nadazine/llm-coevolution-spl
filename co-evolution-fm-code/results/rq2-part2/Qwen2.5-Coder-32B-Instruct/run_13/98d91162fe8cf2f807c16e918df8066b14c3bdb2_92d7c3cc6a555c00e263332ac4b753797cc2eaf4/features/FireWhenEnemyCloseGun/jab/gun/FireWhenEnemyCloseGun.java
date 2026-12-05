package jab.gun;

import robocode.RobotStatus;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Implement fire logic when enemy is close.
        if (bot.enemy.distance < 100) {
            bot.fire(1);
        }
    }
}