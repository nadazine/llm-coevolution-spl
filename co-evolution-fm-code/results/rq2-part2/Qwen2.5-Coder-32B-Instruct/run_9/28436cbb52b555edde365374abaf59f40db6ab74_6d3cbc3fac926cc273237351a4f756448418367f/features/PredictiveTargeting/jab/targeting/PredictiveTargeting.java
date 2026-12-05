package jab.targeting;

import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.awt.geom.Point2D;

public class PredictiveTargeting extends Module {

    public PredictiveTargeting(Module bot) {
        super(bot);
    }

    public void onUpdate(ScannedRobotEvent e) {
        // Implementation for predictive targeting
        double absoluteBearing = getHeadingRadians() + Math.toRadians(e.getBearing());
        double dist = e.getDistance();
        double enemyHeading = Math.toRadians(e.getHeading());
        double enemyVelocity = e.getVelocity();
        double deltaTime = 0;
        double battleFieldHeight = getBattleFieldHeight(), battleFieldWidth = getBattleFieldWidth();
        Point2D.Double enemyLocation = new Point2D.Double(getX() + dist * Math.sin(absoluteBearing), getY() + dist * Math.cos(absoluteBearing));
        double predictX = enemyLocation.x + enemyVelocity * Math.sin(enemyHeading);
        double predictY = enemyLocation.y + enemyVelocity * Math.cos(enemyHeading);

        while ((predictX < 18.0) || (predictY < 18.0) || (predictX > battleFieldWidth - 18.0) || (predictY > battleFieldHeight - 18.0)) {
            deltaTime += 0.1;
            predictX = enemyLocation.x + enemyVelocity * deltaTime * Math.sin(enemyHeading);
            predictY = enemyLocation.y + enemyVelocity * deltaTime * Math.cos(enemyHeading);
        }

        double angle = Math.toRadians(Math.toDegrees(Math.atan2(predictX - getX(), predictY - getY())));
        turnGunRightRadians(angle - getGunHeadingRadians());
        fire(1);
    }
}