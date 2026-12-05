package jab.gun;

import jab.ModuleBot;
import jab.module.Gun;
import jab.module.BulletInfo;

public class ChaseBullet extends Gun {

    public ChaseBullet(ModuleBot bot) {
        super(bot);
    }

    @Override
    public boolean fire() {
        BulletInfo bullet = bot.bulletInfo;
        if (bullet != null) {
            bot.setGunHeading(bullet.heading);
            bot.setGunPower(2);
            bot.fireGun();
            return true;
        }
        return false;
    }

}