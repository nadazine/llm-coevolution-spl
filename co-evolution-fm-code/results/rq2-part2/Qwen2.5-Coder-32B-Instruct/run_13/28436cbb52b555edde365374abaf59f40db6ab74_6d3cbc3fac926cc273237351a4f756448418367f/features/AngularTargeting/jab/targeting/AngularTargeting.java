package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;
import jab.module.BotInfo;
import robocode.HitRobotEvent;

public class AngularTargeting extends Targeting {

    public AngularTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implement angular targeting logic
        // Example: Aiming logic based on angular velocity
        HitRobotEvent e = (HitRobotEvent) bot.getLastEvent();
        if (e != null) {
            double angleToTarget = bot.getHeadingRadians() + Math.toRadians(e.getBearing());
            bot.setTurnGunRightRadians(angleToTarget - bot.getGunHeadingRadians());
            bot.setFire(bot.MAX_BULLET_POWER);
        }
    }

}