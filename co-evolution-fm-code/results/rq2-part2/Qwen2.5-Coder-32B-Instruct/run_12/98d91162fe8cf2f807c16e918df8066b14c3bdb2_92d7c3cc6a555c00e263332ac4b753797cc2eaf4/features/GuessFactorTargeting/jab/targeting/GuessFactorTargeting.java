package jab.targeting;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnGunRight(bot.getHeading() - bot.getGunHeading() + e.getBearing() + Math.random() - 0.5);
    }
}