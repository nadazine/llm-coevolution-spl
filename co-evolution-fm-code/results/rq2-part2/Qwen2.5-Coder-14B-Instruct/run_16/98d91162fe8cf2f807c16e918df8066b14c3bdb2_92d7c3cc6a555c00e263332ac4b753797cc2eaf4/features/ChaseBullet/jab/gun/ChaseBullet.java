package jab.gun;

import jab.module.Gun;
import jab.module.Module;
import jab.module.BulletInfo;

public class ChaseBullet extends Gun {

    public ChaseBullet(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        if (bot.bulletsInfo.size() > 0) {
            bot.gun.fire();
        }
    }

}