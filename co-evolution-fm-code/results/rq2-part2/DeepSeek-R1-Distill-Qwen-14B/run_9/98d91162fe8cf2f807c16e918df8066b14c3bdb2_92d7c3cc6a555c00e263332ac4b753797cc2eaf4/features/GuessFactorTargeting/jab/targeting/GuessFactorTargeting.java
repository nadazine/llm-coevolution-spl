package jab.targeting;

import jab.module.Targeting;
import robocode.*;

public class GuessFactorTargeting extends Targeting {
    @Override
    public void calculateTarget() {
        double distance = getDistance(enemyBot);
        double factor = Math.min(3.0, Math.max(0.0, (enemyBot.getAbsoluteValue(RobocodeConstants.GUN_TURN_RATE) / 360.0) * distance));
        double predictedX = enemyBot.getX() + factor * Math.cos(enemyBot.getGunHeading() * Math.PI / 180);
        double predictedY = enemyBot.getY() + factor * Math.sin(enemyBot.getGunHeading() * Math.PI / 180);
        bot.setTarget(predictedX, predictedY);
    }
}