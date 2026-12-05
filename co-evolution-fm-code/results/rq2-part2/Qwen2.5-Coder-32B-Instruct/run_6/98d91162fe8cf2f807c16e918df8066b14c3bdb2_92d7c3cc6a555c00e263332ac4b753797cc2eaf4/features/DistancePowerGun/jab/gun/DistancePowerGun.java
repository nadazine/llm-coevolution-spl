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
        double power = 3 - (e.getDistance() / 1000);
        bot.fire(power);
    }
}