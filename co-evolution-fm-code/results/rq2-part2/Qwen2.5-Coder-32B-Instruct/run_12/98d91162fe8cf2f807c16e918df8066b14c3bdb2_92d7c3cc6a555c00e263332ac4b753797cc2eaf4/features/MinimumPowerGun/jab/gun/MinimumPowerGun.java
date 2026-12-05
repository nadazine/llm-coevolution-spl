package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Gun;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnGunRight(bot.getHeading() - bot.getGunHeading() + e.getBearing());
        bot.fire(0.1);
    }
}