package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {
    public PowerAccordingToEnemyEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double power = Math.min(3, e.getEnergy() / 8);
        bot.fire(power);
    }
}