package jab.gun;

import robocode.Event;
import robocode.HitByBulletEvent;
import robocode.util.Utils;
import jab.module.Module;
import jab.module.Gun;
import robocode.Robot;

public class ChaseBullet extends Gun {

    private double lastTurn = 0;

    public ChaseBullet(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent event) {
        double bulletPower = 3.0;
        double distance = event.getDistance();
        double turnAngle = Utils.normalRelativeAngle(Utils.absoluteBearing(bot.getX(), bot.getY(), event.getX(), event.getY()) - bot.getGunHeadingRadians());
        bot.turnGunRight(turnAngle);
        bot.setTurnRadarRightRadians(2 * event.getBearingRadians());
        bot.setAdjustGunForRobotTurn(true);
        bot.fire(bulletPower);
        lastTurn = bot.getRadarHeading();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof HitByBulletEvent) {
            HitByBulletEvent hitEvent = (HitByBulletEvent) event;
            double angle = hitEvent.getBearing() + bot.getGunHeadingRadians();
            double bulletSpeed = 20 - 3 * hitEvent.getPower();
            double offset = Math.asin(8 / bulletSpeed);
            lastTurn += Math.toRadians(180 * offset);
            bot.setTurnRadarRightRadians(Utils.normalRelativeAngle(lastTurn - bot.getRadarHeading()));
        }
    }
}