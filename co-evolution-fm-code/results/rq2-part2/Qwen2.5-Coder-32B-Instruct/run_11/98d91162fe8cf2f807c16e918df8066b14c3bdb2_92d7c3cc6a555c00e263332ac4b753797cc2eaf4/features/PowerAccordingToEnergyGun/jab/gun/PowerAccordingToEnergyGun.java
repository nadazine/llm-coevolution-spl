package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class PowerAccordingToEnergyGun extends Module {

    public PowerAccordingToEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double firePower = Math.min(bot.getEnergy() / 3, 3);
        bot.setFire(firePower);
    }
}