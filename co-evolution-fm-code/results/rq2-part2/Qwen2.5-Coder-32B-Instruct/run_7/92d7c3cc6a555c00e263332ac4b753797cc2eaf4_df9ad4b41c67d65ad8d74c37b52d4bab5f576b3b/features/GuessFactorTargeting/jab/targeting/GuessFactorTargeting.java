package jab.targeting;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

public class GuessFactorTargeting {

    private AdvancedRobot robot;
    private double[] guessFactors = new double[19]; // 9 left, 9 right, 1 head-on

    public GuessFactorTargeting(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        double absBearing = robot.getHeadingRadians() + e.getBearingRadians();
        double enemyDistance = e.getDistance();
        double enemyEnergy = e.getEnergy();
        double enemyHeading = e.getHeadingRadians();
        double enemyVelocity = e.getVelocity();

        double deltaTime = 0;
        double myX = robot.getX();
        double myY = robot.getY();
        double enemyX = myX + Math.sin(absBearing) * enemyDistance;
        double enemyY = myY + Math.cos(absBearing) * enemyDistance;
        double predictX = enemyX;
        double predictY = enemyY;
        while((++deltaTime) * (18.0 / enemyVelocity) < enemyDistance / enemyVelocity + 1) {
            double predictHeading = enemyHeading + Math.signum(enemyVelocity) * (11.0 - 3.0 * enemyEnergy / 40.0);
            predictHeading = Utils.normalRelativeAngle(predictHeading);
            double predictVelocity = enemyVelocity - 0.75 * Math.signum(enemyVelocity);
            predictX += Math.sin(predictHeading) * predictVelocity;
            predictY += Math.cos(predictHeading) * predictVelocity;
            enemyEnergy -= 0.05;
            if.enemyEnergy <= 0) break;
        }

        double angle = Math.atan2(predictX - myX, predictY - myY);
        double guessFactor = Math.sin(angle - absBearing);

        int index = (int) Math.round(9.0 * guessFactor);
        if(index == 9) index = 8;
        int direction = 1;
        if(guessFactor < 0) {
            index = -index - 1;
            direction = -1;
        }

        guessFactors[index] += direction * 1;

        double bestGuessFactor = java.util.Arrays.stream(guessFactors).max().getAsDouble();
        int bestIndex = java.util.Arrays.asList(guessFactors).indexOf(bestGuessFactor);
        bestGuessFactor = ((double) bestIndex) / 9;
        if(bestIndex < 0) {
            bestGuessFactor = bestGuessFactor * -1 - .1111;
        }

        double aim = absBearing + Math.asin(bestGuessFactor);
        robot.setTurnGunRightRadians(Utils.normalRelativeAngle(aim - robot.getGunHeadingRadians()));
        robot.setFire(3 - Math.abs(bestGuessFactor) * 2);
    }
}