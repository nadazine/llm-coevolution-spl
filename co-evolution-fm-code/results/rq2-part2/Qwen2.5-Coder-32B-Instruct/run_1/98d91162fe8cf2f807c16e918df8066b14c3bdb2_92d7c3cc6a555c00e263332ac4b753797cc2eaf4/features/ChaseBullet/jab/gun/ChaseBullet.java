package jab.gun;

import jab.module.BotInfo;
import jab.module.BulletInfo;
import jab.module.Gun;

public class ChaseBullet extends Gun {

    public ChaseBullet(Gun gun) {
        super(gun);
    }

    @Override
    public void fire() {
        BulletInfo lastBulletFired = bot.lastBulletFired;
        if (lastBulletFired != null) {
            BotInfo enemy = bot.enemy;
            double predictedX = lastBulletFired.xpath + Math.cos(Math.toRadians(lastBulletFired.bearing)) * lastBulletFired.distance;
            double predictedY = lastBulletFired.ypath + Math.sin(Math.toRadians(lastBulletFired.bearing)) * lastBulletFired.distance;
            double power = Math.min(3, Math.max(1, bot.getEnergy() / 15));
            bot.setFire(power);
        }
    }
}