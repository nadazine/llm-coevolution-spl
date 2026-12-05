package jab.targeting;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;
import java.util.HashMap;
import java.util.Map;

public class GuessFactorTargeting extends Targeting {
    private Map<String, Integer> hitCount = new HashMap<>();
    private Map<String, double[]> guessFactors = new HashMap<>();
    private int maxGuessFactor = 20;
    private double[] factorBuckets = new double[maxGuessFactor * 2 + 1];

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void target() {
        BotInfo selected = bot.getEnemy();
        if (selected != null) {
            double absoluteBearing = bot.getRobot().getHeadingRadians() + selected.getBearingRadians();
            double dist = selected.getDistance();
            double bulletPower = 1.0;
            double lateralVelocity = selected.getVelocity() * Math.sin(selected.getHeadingRadians() - absoluteBearing);
            int direction = (lateralVelocity >= 0) ? 1 : -1;

            double[] guessFactorsArray = guessFactors.get(selected.getName());
            if (guessFactorsArray == null) {
                guessFactorsArray = new double[maxGuessFactor * 2 + 1];
                guessFactors.put(selected.getName(), guessFactorsArray);
            }

            double guessFactor = (min(1, max(-1, lateralVelocity / 8)) * maxGuessFactor) * direction + (maxGuessFactor);
            int index = ((int) (Math.round(guessFactor)));
            guessFactorsArray[index] += 1;

            int bestIndex = 0;
            for (int i = 1; i < guessFactorsArray.length; i++) {
                if (guessFactorsArray[i] > guessFactorsArray[bestIndex]) {
                    bestIndex = i;
                }
            }

            double aim = absoluteBearing - Math.asin(max(-1, min(1, (guessFactorArray[bestIndex] / dist))));
            bot.getRobot().setTurnGunRightRadians(AngleUtils.normalRelativeAngle(aim - bot.getRobot().getGunHeadingRadians()));
            bot.getRobot().setFire(bulletPower);
        }
    }
}