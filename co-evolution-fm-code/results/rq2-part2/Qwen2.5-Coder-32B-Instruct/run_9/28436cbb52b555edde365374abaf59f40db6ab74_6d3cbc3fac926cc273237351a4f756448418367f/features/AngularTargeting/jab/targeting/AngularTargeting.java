package jab.targeting;

import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class AngularTargeting extends Module {

    public AngularTargeting(Module bot) {
        super(bot);
    }

    public void onUpdate(ScannedRobotEvent e) {
        // Implementation for angular targeting
        double absoluteBearing = getHeadingRadians() + Math.toRadians(e.getBearing());
        double enemyHeading = Math.toRadians(e.getHeading());
        double deltaTime = e.getDistance() / (20 - 3 * Math.abs(e.getVelocity()));
        double futureX = getX() + e.getDistance() * Math.sin(absoluteBearing + enemyHeading * deltaTime);
        double futureY = getY() + e.getDistance() * Math.cos(absoluteBearing + enemyHeading * deltaTime);
        double angle = Math.toRadians(Math.toDegrees(Math.atan2(futureX - getX(), futureY - getY())));
        turnGunRightRadians(angle - getGunHeadingRadians());
        fire(1);
    }
}