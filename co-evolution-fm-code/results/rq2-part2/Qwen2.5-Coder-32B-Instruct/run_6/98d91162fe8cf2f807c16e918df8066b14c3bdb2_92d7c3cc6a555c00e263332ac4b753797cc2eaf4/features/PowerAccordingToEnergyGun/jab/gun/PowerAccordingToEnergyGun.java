package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {
    public PowerAccordingToEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double power = Math.min(3, bot.getEnergy() / 10);
        bot.fire(power);
    }
}