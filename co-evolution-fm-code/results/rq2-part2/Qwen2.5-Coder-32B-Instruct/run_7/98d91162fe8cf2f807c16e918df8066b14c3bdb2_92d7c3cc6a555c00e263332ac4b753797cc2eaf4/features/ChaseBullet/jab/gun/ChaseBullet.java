package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import javolution.util.FastList;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;
import robocode.BulletHitEvent;
import robocode.BulletMissedEvent;

public class ChaseBullet extends Gun {

    public ChaseBullet(Module bot) {
        super(bot);
    }

    private double chaseAngle;

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        BotInfo e = getBotInfo(event);
        if (!e.teammate) {
            bot.setTurnGunRightRadians(robocode.util.Utils.normalRelativeAngle(Math.atan2(e.y - bot.y, e.x - bot.x) - bot.getGunHeadingRadians()));
            bot.fire(3);
        }
    }

    @Override
    public void onBulletHit(BulletHitEvent event) {
        // Logic to adjust the gun for future shots based on hit
        chaseAngle = robocode.util.Utils.normalRelativeAngle(event.getBearingRadians() - bot.getGunHeadingRadians());
        bot.setTurnGunRightRadians(chaseAngle);
        bot.fire(3);
    }

    @Override
    public void onBulletMissed(BulletMissedEvent event) {
        // Logic to adjust the gun for future shots based on miss
        chaseAngle = robocode.util.Utils.normalRelativeAngle(event.getBearingRadians() - bot.getGunHeadingRadians());
        bot.setTurnGunRightRadians(-chaseAngle);
        bot.fire(3);
    }
}