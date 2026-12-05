package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Gun bot) {
        super(bot);
    }

    @Override
    public void fire() {
        if (bot.enemy != null && bot.enemy.distance < 200) {
            bot.setFireBullet(3);
        }
    }
}