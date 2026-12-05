package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.HitByBulletEvent;
import jab.module.Module;
import jab.module.Gun;

public class ChaseBullet extends Gun {

    public ChaseBullet(Module bot) {
        super(bot);
    }

    public void fireScannedRobot(ScannedRobotEvent e) {
        ((AdvancedRobot) bot.robot).setMaxTurnRate(10);
        ((AdvancedRobot) bot.robot).setMaxVelocity(8);
        ((AdvancedRobot) bot.robot).turnRight(e.getBearing() + 90);
        ((AdvancedRobot) bot.robot).ahead(100);
    }

    public void onSelectTarget() {}

    public void onHitByBullet(HitByBulletEvent e) {
        if (e.getPower() > 2) {
            ((AdvancedRobot) bot.robot).turnRight(e.getBearingRadians() + Math.PI / 2);
            ((AdvancedRobot) bot.robot).ahead(100);
        }
    }
}