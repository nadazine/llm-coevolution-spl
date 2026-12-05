package jab.gun;

import jab.module.BulletInfo;
import jab.module.Gun;
import java.util.HashMap;
import java.util.Iterator;

public class ChaseBullet extends Gun {

    public ChaseBullet(Gun bot) {
        super(bot);
    }

    @Override
    public void fire() {
        if (bot.enemy != null) {
            HashMap<Integer, BulletInfo> bulletMap = bot.bulletInfo;
            Iterator<BulletInfo> iterator = bulletMap.values().iterator();
            while (iterator.hasNext()) {
                BulletInfo bullet = iterator.next();
                if (bullet.owner.getName().equals(bot.enemy.name)) {
                    bot.setTurnGunHeading(Math.toDegrees(bullet.heading));
                    bot.setFireBullet(3);
                }
            }
        }
    }
}