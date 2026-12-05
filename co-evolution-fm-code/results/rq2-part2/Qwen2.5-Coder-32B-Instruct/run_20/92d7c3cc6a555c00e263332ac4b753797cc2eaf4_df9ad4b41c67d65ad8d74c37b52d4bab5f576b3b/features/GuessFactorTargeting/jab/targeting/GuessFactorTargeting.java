package jab.targeting;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;
import jab.module.Targeting;
import java.awt.geom.Point2D;

public class GuessFactorTargeting extends Targeting {

    private double guessFactor;

    public GuessFactorTargeting(Module bot) {
        super(bot);
        this.guessFactor = 0.5;
    }

    @Override
    public void target(ScannedRobotEvent e) {
        AdvancedRobot bot = getBot();
        double absBearing = bot.getHeadingRadians() + e.getBearingRadians();
        double lateralVelocity = e.getVelocity() * Math.sin(e.getHeadingRadians() - absBearing);

        int direction = 1;
        if (Math.cos(e.getHeadingRadians() - absBearing) < 0) {
            direction = -1;
        }

        double guessFactorRange = Math.min(Math.abs(lateralVelocity / bot.getMaxVelocity()), 1.0);
        double guessFactorStepSize = guessFactorRange / 8.0;
        double bestGuessFactor = 0;
        double maxBulletPower = bot.getEnergy();
        double closestDistance = 1200;
        for (double guess = -guessFactorRange; guess <= guessFactorRange; guess += guessFactorStepSize) {
            double bulletPower = Math.min(3.0 - Math.abs(guess), maxBulletPower);
            double bulletVelocity = 20 - 3 * bulletPower;
            long travelTime = (long) (Math.abs(Point2D.distance(bot.getX(), bot.getY(),
                    bot.getX() + e.getDistance() * Math.sin(absBearing),
                    bot.getY() + e.getDistance() * Math.cos(absBearing)) / bulletVelocity);
            double futureX = e.getX() + direction * lateralVelocity * travelTime;
            double futureY = e.getY() + lateralVelocity * travelTime / 2;
            double distance = Point2D.distance(bot.getX(), bot.getY(), futureX, futureY);
            if (distance < closestDistance) {
                closestDistance = distance;
                bestGuessFactor = guess;
            }
        }
        bot.setTurnGunRightRadians(normalRelativeAngle(absBearing - bot.getGunHeadingRadians() + bestGuessFactor * Math.asin(lateralVelocity / bulletVelocity)));
        bot.setFire(bulletPower);
    }
}