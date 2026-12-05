package jab.targeting;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.HitRobotEvent;
import jab.module.Targeting;

import java.util.ArrayList;
import java.util.List;

public class GuessFactorTargeting extends Targeting {
    private List<Double> guessFactors = new ArrayList<>();

    public GuessFactorTargeting(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double bestGuessFactor = guessFactors.get(Math.min(guessFactors.size() - 1, (int) Math.random() * guessFactors.size()));
        bot.setTurnGunRightRadians(Utils.normalRelativeAngle(e.getBearingRadians() + e.getHeadingRadians() * bestGuessFactor - bot.getGunHeadingRadians()));
        bot.setFire(Math.min(3, bot.getEnergy() / 10));
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        guessFactors.add(e.getBearing() / e.getVelocity());
    }
}