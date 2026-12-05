package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(Gun bot) {
        super(bot);
    }

    @Override
    public void fire() {
        if (bot.enemy != null) {
            double power = Math.min(3, bot.enemy.energy);
            bot.setFireBullet(power);
        }
    }
}