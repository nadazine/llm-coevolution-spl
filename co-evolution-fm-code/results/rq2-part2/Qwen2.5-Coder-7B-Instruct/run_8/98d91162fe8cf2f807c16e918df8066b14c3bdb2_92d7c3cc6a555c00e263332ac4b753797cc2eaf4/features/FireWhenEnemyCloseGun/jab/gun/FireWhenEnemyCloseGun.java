package jab.gun;

import jab.module.BulletInfo;
import jab.module.BulletInfoEnemy;
import jab.module.Gun;

public class FireWhenEnemyCloseGun implements Gun {
    private Module bot;

    public FireWhenEnemyCloseGun(Module bot) {
        this.bot = bot;
    }

    @Override
    public void fire() {
        if (bot.enemyDistance < bot.enemyDetectionRange) {
            bot.pew();
        }
    }
}