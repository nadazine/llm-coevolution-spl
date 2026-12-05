package jab.targeting;

import jab.module.Module;
import jab.module.Part;
import jab.module.Radar;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class GuessFactorTargeting extends Part {

    private final Radar radar;
    private final Map<String, double[]> guessFactors = new HashMap<>();

    public GuessFactorTargeting(AdvancedRobot bot) {
        super(bot);
        this.radar = get(Radar.class);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double absoluteBearing = bot.getHeadingRadians() + e.getBearingRadians();
        double distance = e.getDistance();
        String name = e.getName();

double[] changeInHeading = guessFactors.getOrDefault(name, new double[20]);
        double lateralVelocityComponent = e.getVelocity() * Math.sin(e.getHeadingRadians() - absoluteBearing);
        guessFactors.put(name, changeInHeading);

        double bulletPower = 3; // Assume a fixed bullet power for simplicity
        int iterations = (int) Math.ceil(distance / (20 - 3 * bulletPower));
        double guessFactor = 1;
        double bestGuessFactor = 0;
        int bestScore = 0;

        for (double gf = -2; gf <= 2; gf += 0.1) {
            double projectedBearing = absoluteBearing + (gf * lateralVelocityComponent / distance);
            int score = 0;
            for(int t = 0; t < iterations; t++) {
                double changeInHeadingAdjustment = 1;
                if (t < changeInHeading.length) {
                    changeInHeadingAdjustment = 1 - Math.abs(changeInHeading[t]);
                }
                projectedBearing += gf * lateralVelocityComponent / distance * changeInHeadingAdjustment;
                double targetAngle = bot_NORMALIZE(projectedBearing);
                for (Integer lastAngleHitByBullet : radar.getLastAnglesHitByBullet()) {
                    if(targetAngle == lastAngleHitByBullet) {
                        score++;
                    }
                }
            }

            if (score > bestScore) {
                bestScore = score;
                bestGuessFactor = gf;
            }
        }

        bot.setTurnGunRightRadians(bot_NORMALIZE(projectedBearing - (bot.getGunHeadingRadians())) - bot.getGunHeadingRadians());
        bot.setFire(bulletPower);
    }

    private double bot_NORMALIZE(double angle) {
        if (angle < -Math.PI) {
            angle += 2 * Math.PI;
        }
        if (angle > Math.PI) {
            angle -= 2 * Math.PI;
        }
        return angle;
    }
}