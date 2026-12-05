package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class ChaseBullet extends Gun {

    public ChaseBullet(Module bot) {
        super(bot);
    }

    public void fire() {
        // Implementation for ChaseBullet
        // Fire in the direction of the closest bullet
        // For brevity, placeholder code is shown here
        if (bot.closestBullet != null) {
            double bearing = bot.getAngleTo(bot.closestBullet.x, bot.closestBullet.y);
            bot.fireBullet((int) bearing);
        }
    }

}