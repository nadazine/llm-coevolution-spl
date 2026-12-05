package jab.targeting;

import robocode.AdvancedRobot;
import robocode.HitByBulletEvent;
import robocode.HitRobotEvent;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class GuessFactorTargeting {
    private AdvancedRobot robot;
    private ArrayList<double[]> enemyLocations;
    private ArrayList<double[]> shots;
    private static final int BINS = 36;
    private static final int MAX_GUESS_FACTORS = 20;

    public GuessFactorTargeting(AdvancedRobot robot) {
        this.robot = robot;
        enemyLocations = new ArrayList<>();
        shots = new ArrayList<>();
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        double absBearing = robot.getHeadingRadians() + e.getBearingRadians();
        Point2D.Double enemyLocation = new Point2D.Double(robot.getX() + e.getDistance() * Math.sin(absBearing), robot.getY() + e.getDistance() * Math.cos(absBearing));
        enemyLocations.add(new double[]{enemyLocation.x, enemyLocation.y});
    }

    public void onHitRobot(HitRobotEvent e) {
        // Handle hitting another robot if necessary
    }

    public void onHitByBullet(HitByBulletEvent e) {
        // Handle being hit by a bullet
        double absBearing = robot.getHeadingRadians() + e.getBearingRadians();
        double bulletPower = e.getBulletPower();
        double bulletSpeed = (20 - bulletPower) / 3;
        Point2D.Double bulletLocation = new Point2D.Double(robot.getX() + e.getDistance() * Math.sin(absBearing), robot.getY() + e.getDistance() * Math.cos(absBearing));
        shots.add(new double[]{bulletLocation.x, bulletLocation.y, bulletSpeed});
    }

    public void fire(double firePower) {
        if (enemyLocations.size() == 0 || shots.size() == 0) {
            return;
        }
        double bestGuessFactor = 0;
        double closestDistance = Double.MAX_VALUE;
        for (double[] enemyLocation : enemyLocations) {
            double distance = Point2D.distance(robot.getX(), robot.getY(), enemyLocation[0], enemyLocation[1]);
            if (distance < closestDistance) {
                closestDistance = distance;
                bestGuessFactor = calculateBestGuessFactor(enemyLocation);
            }
        }
        double bulletPower = Math.min(firePower, robot.getEnergy() - 0.1);
        double bulletSpeed = (20 - bulletPower) / 3;
        double absBearing = Math.atan2(enemyLocations.get(enemyLocations.size() - 1)[1] - robot.getY(), enemyLocations.get(enemyLocations.size() - 1)[0] - robot.getX());
        double headingRadians = Utils.normalAbsoluteAngle(robot.getHeadingRadians() + bestGuessFactor * bulletSpeed);
        double turnRadians = Utils.normalRelativeAngle(headingRadians - robot.getGunHeadingRadians());
        robot.turnGunRightRadians(turnRadians);
        robot.fire(bulletPower);
    }

    private double calculateBestGuessFactor(double[] targetLocation) {
        double closestDistance = Double.MAX_VALUE;
        double bestGuessFactor = 0;
        for (double guessFactor = -MAX_GUESS_FACTORS; guessFactor <= MAX_GUESS_FACTORS; guessFactor += 0.1) {
            double distance = calculateBulletHitDistance(targetLocation, guessFactor);
            if (distance < closestDistance) {
                closestDistance = distance;
                bestGuessFactor = guessFactor;
            }
        }
        return bestGuessFactor;
    }

    private double calculateBulletHitDistance(double[] targetLocation, double guessFactor) {
        double bestDistance = Double.MAX_VALUE;
        for (double[] shot : shots) {
            double distance = simulateBulletHitDistance(targetLocation, shot, guessFactor);
            if (distance < bestDistance) {
                bestDistance = distance;
            }
        }
        return bestDistance;
    }

    private double simulateBulletHitDistance(double[] targetLocation, double[] shot, double guessFactor) {
        double closestDistance = Double.MAX_VALUE;
        for (int i = 0; i <= 50; i++) {
            double bulletX = shot[0] + i * shot[2] * Math.sin(shot[3] + guessFactor * i * shot[2]);
            double bulletY = shot[1] + i * shot[2] * Math.cos(shot[3] + guessFactor * i * shot[2]);
            double distance = Point2D.distance(bulletX, bulletY, targetLocation[0], targetLocation[1]);
            if (distance < closestDistance) {
                closestDistance = distance;
            }
        }
        return closestDistance;
    }
}