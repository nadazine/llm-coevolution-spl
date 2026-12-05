package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import robocode.ScannedRobotEvent;

public class GuessFactorTargeting extends Targeting {

    private double[] guessFactors;
    private int[] guessHits;
    private int index;
    private int bulletPower;

    public GuessFactorTargeting(Module bot) {
        super(bot);
        guessFactors = new double[20];
        guessHits = new int[20];
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.fireBullet(bulletPower);
        double absBearing = bot.getHeadingRadians() + e.getBearingRadians();
        double lateralVelocity = e.getVelocity() * Math.sin(e.getHeadingRadians() - absBearing);
        double bulletVelocity = 20 - 3 * bulletPower;
        double maxEscapeAngle = Math.asin(8 / bulletVelocity);
        double enemyHeadingChange = Math.min(Math.abs(lateralVelocity / bulletVelocity), maxEscapeAngle);
        double angleOffset = Math.max(-maxEscapeAngle, Math.min(maxEscapeAngle, enemyHeadingChange));

        index = 0;
        for (int i = 0; i < 19; i++) {
            guessFactors[i + 1] = guessFactors[i] + angleOffset;
        }

        double bestGuessFactor = 0;
        int bestGuessHit = Integer.MIN_VALUE;
        for (int i = 0; i < guessHits.length; i++) {
            if (guessHits[i] > bestGuessHit) {
                bestGuessHit = guessHits[i];
                bestGuessFactor = guessFactors[i];
            }
        }

        bot.setTurnGunRightRadians(absBearing - bot.getGunHeadingRadians() + bestGuessFactor);
    }

    public void onBulletHit(BotInfo enemy, double power) {
        guessHits[index]++;
    }
}