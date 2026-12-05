package jab.targeting;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double bulletPower = 3;
        double angleOffset = e.getBearingRadians() + bot.getHeadingRadians() - bot.getGunHeadingRadians();
        double guessFactor = angleOffset / Math.abs(angleOffset);
        bot.setTurnGunRightRadians(angleOffset);
        bot.setFire(bulletPower);
    }
}