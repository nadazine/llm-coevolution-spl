package jab.targeting;

import jab.module.Module;
import jab.module.Part;
import robocode.ScannedRobotEvent;

public class GuessFactorTargeting extends Part implements Targeting {
    private double lastScanTime;
    private double lastDistance;
    private double lastEnergy;
    private double lastHeading;
    private double lastVelocity;
    private double lastDirection;
    private double guessFactor;

    public GuessFactorTargeting(Module bot) {
        super(bot);
        guessFactor = 0;
    }

    public void execute() {
        if (bot.getTime() - lastScanTime > 1) {
            guessFactor = 0;
        }
        double bulletPower = Math.min(3, Math.max(.1, bot.energy - bot.enemy.energy));
        double distance = bot.enemy.distance;
        double headingChange = (bot.enemy.heading - lastHeading) / bot.getTimeDelta(lastScanTime);
        double absHeadingChange = Math.abs(headingChange);
        if (absHeadingChange > 2) {
            headingChange = Math.signum(headingChange) * 2;
        }
        double lateralVelocity = absHeadingChange * bot.enemy.velocity;
        double maxEscapeAngle = Math.asin(8 / (distance - 17));
        double lateralDirection = Math.signum(headingChange);
        double guess = lateralVelocity * lateralDirection;
        guess += guessFactor * Math.max(-maxEscapeAngle, Math.min(maxEscapeAngle, guess));
        double angleToEnemy = bot.utils.absoluteBearing(bot.getX(), bot.getY(), bot.enemy.getX(), bot.enemy.getY());
        bot.setTurnGunRightRadians(angleToEnemy - bot.getGunHeadingRadians() + guess);
        bot.setFire(bulletPower);
        lastScanTime = bot.getTime();
        lastDistance = bot.enemy.distance;
        lastEnergy = bot.enemy.energy;
        lastHeading = bot.enemy.heading;
        lastVelocity = bot.enemy.velocity;
        lastDirection = lateralDirection;
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        double absBearing = bot.utils.absoluteBearing(bot.getX(), bot.getY(), e.getX(), e.getY());
        double bearingFromGun = bot.utils.normalRelativeAngle(absBearing - bot.getGunHeading());
        double distance = e.getDistance();
        double bulletPower = Math.min(3, Math.max(.1, bot.energy - e.getEnergy()));
        double bulletSpeed = 20 - 3 * bulletPower;
        long time = (long)(distance / bulletSpeed);
        double maxEscapeAngle = Math.asin(8 / (distance - 17));
        if (Math.abs(bearingFromGun) <= maxEscapeAngle) {
            guessFactor += bearingFromGun / maxEscapeAngle;
        }
    }
}