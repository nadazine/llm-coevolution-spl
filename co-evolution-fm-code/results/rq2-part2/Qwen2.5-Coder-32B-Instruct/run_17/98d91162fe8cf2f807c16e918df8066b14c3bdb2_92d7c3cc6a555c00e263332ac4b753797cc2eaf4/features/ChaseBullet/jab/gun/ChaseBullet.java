package jab.gun;

import jab.module.BotInfo;
import jab.module.BulletInfoEnemy;
import jab.module.Module;
import jab.module.Gun;

public class ChaseBullet extends Gun {

    public ChaseBullet(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            BulletInfoEnemy lastBullet = (BulletInfoEnemy) enemy.lastBullet;
            if (lastBullet != null) {
                // Implement logic to chase the last bullet fired by the enemy
                bot.turnGunTowards(lastBullet.getFutureX(enemy, bot.getTime()), lastBullet.getFutureY(enemy, bot.getTime()));
                bot.setFire(lastBullet.getPower());
            }
        }
    }
}