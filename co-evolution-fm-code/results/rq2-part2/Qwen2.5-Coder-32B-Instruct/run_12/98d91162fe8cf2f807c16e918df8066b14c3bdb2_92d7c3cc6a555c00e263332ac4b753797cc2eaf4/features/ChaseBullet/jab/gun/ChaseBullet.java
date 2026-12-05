package jab.gun;

import robocode.AdvancedRobot;
import robocode.BulletHitBulletEvent;
import robocode.BulletHitEvent;
import robocode.BulletMissedEvent;
import robocode.BulletRippedEvent;
import robocode.ScannedRobotEvent;
import jab.module.Gun;

public class ChaseBullet extends Gun {

    public ChaseBullet(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnGunRight(bot.getHeading() - bot.getGunHeading() + e.getBearing());
        bot.fire(1.0);
    }

    public void onBulletHit(BulletHitEvent e) {}
    public void onBulletMissed(BulletMissedEvent e) {}
    public void onBulletHitBullet(BulletHitBulletEvent e) {}
    public void onBulletRipped(BulletRippedEvent e) {}
}