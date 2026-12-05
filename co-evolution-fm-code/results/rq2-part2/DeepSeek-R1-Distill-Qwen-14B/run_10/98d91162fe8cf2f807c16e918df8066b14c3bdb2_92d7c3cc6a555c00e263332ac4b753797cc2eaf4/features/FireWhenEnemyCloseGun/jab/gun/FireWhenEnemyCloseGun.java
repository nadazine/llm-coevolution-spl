package jab.gun;

import jab.module.Module;

public class FireWhenEnemyCloseGun extends Gun {
    private Module bot;

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
        this.bot = bot;
    }

    public void fire() {
        if (bot.gameInfo.enemies.size() > 0) {
            bot.bullets.putUserBullet(this, 5.0);
        }
    }
}