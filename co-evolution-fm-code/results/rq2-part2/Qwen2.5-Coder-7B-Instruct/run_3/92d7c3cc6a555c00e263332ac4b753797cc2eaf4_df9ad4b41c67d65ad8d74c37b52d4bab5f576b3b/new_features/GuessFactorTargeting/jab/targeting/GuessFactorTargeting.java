package jab.targeting;

import jab.module.BulletInfo;
import jab.module.Radar;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        Radar radar = bot.radar;
        BulletInfo bullet = radar.closestEnemyBullet;
        if (bullet != null) {
            double slope = (bullet.y - bot.y) / (bullet.x - bot.x);
            bot.gun.direction = Math.atan(slope) + Math.PI / 2;
        }
    }

}