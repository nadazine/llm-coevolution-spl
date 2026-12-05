package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class ChaseBullet extends Gun {
    private double lastBulletDistance = Double.MAX_VALUE;

    public ChaseBullet(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        if (lastBulletDistance > bot.bullet.getDistance()) {
            bot.fire();
        }
        lastBulletDistance = bot.bullet.getDistance();
    }
}