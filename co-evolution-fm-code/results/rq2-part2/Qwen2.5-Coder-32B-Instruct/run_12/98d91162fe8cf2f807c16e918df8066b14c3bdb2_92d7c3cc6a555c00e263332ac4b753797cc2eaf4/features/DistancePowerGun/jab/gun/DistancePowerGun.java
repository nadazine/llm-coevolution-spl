package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Gun;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double firepower = 300 / e.getDistance();
        bot.setTurnGunRight(bot.getHeading() - bot.getGunHeading() + e.getBearing());
        bot.fire(firepower);
    }
}