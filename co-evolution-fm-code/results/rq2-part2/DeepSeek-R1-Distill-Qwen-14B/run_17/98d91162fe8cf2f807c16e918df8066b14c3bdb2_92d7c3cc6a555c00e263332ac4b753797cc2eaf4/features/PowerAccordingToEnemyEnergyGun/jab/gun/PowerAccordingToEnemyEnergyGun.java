package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {
    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.bulletInfo != null && bot.bulletInfo.energy > 0) {
            if (bot.enemy != null) {
                bot.bulletInfo.power = (int)(bot.enemy.energy * 100);
            } else {
                bot.bulletInfo.power = 0;
            }
            super.fire();
        }
    }
}