package jab.targeting;

import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class CircularTargeting extends Module {

    public CircularTargeting(Module bot) {
        super(bot);
    }

    public void onUpdate(ScannedRobotEvent e) {
        // Implementation for circular targeting
        double angle = Math.toRadians(e.getBearing() + getHeading());
        double distance = e.getDistance();
        double x = getX() + Math.sin(angle) * distance;
        double y = getY() + Math.cos(angle) * distance;
        turnGunRightRadians(Math.atan2(x - getX(), y - getY()) - getGunHeadingRadians());
        fire(Math.min(2, getEnergy() - .1));
    }
}