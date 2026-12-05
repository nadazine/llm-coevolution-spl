package jab.targeting;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.HashMap;
import java.util.Map;

public class GuessFactorTargeting {
    public static class GuessFactor {
        private int hits;
        private int count;

        public GuessFactor() {}

        public void hit() {
            hits++;
            count++;
        }

        public void miss() {
            count++;
        }

        public double getAccuracy() {
            if (count == 0) return 0;
            return (double) hits / count;
        }
    }

    private AdvancedRobot robot;
    private Map<String, GuessFactor[]> enemyGuessFactors;
    private GuessFactor[] currentGuessFactors;
    private int lastGuessFactorIndex;

    public GuessFactorTargeting(AdvancedRobot robot) {
        this.robot = robot;
        this.enemyGuessFactors = new HashMap<>();
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        if (!enemyGuessFactors.containsKey(e.getName())) {
            enemyGuessFactors.put(e.getName(), new GuessFactor[19]);
            for (int i = 0; i < enemyGuessFactors.get(e.getName()).length; i++) {
                enemyGuessFactors.get(e.getName())[i] = new GuessFactor();
            }
        }
        currentGuessFactors = enemyGuessFactors.get(e.getName());
        double bulletPower = 3;
        double maxEscapeAngle = Math.asin(8.0 / (20 - 3 * bulletPower));
        double absoluteBearing = robot.getHeadingRadians() + e.getBearingRadians();
        double lateralVelocity = e.getVelocity() * Math.sin(e.getHeadingRadians() - absoluteBearing);
        if (lateralVelocity == 0) {
            lastGuessFactorIndex = 0;
            GuessFactor guessFactor = currentGuessFactors[lastGuessFactorIndex];
            guessFactor.miss();
            return;
        }
        int currentIndex;
        double lateralDirection = Math.signum(lateralVelocity);
        for (int sampleIndex = 0; sampleIndex < 40; sampleIndex++) {
            double guessFactor = maxEscapeAngle * lateralDirection * (1 - (double) sampleIndex / 40);
            double predictedAngle = absoluteBearing + guessFactor;
            double predictedX = e.getX() + Math.sin(predictedAngle) * e.getVelocity() * sampleIndex;
            double predictedY = e.getY() + Math.cos(predictedAngle) * e.getVelocity() * sampleIndex;
            double angleToPredicted = robot.getHeadingRadians() - Math.atan2(robot.getY() - predictedY, robot.getX() - predictedX);
            currentIndex = (int) Math.round(angularBearingNormalize(angleToPredicted) / maxEscapeAngle);
            if (currentIndex < 0) {
                currentIndex += 19;
            }
            GuessFactor sampleGuessFactor = currentGuessFactors[currentIndex];
            double hitProbability = sampleGuessFactor.getAccuracy();
            if (hitProbability > 0.1) {
                robot.setTurnGunRightRadians(robocode.util.Utils.normalRelativeAngle(predictedAngle - robot.getGunHeadingRadians()));
                double firePower = Math.min(3.0, Math.min(robot.getEnergy() - 0.1, e.getEnergy()));
                robot.setFire(firePower);
                lastGuessFactorIndex = currentIndex;
                GuessFactor _guessFactor = currentGuessFactors[lastGuessFactorIndex];
                _guessFactor.hit();
                return;
            }
        }
        lastGuessFactorIndex = 0;
        GuessFactor _guessFactor = currentGuessFactors[lastGuessFactorIndex];
        _guessFactor.miss();
        robot.setTurnGunRightRadians(robocode.util.Utils.normalRelativeAngle(absoluteBearing - robot.getGunHeadingRadians()));
        double firePower = Math.min(3.0, Math.min(robot.getEnergy() - 0.1, e.getEnergy()));
        robot.setFire(firePower);
    }

    private double angularBearingNormalize(double angle) {
        while (angle > Math.PI) angle -= 2 * Math.PI;
        while (angle < -Math.PI) angle += 2 * Math.PI;
        return angle;
    }
}