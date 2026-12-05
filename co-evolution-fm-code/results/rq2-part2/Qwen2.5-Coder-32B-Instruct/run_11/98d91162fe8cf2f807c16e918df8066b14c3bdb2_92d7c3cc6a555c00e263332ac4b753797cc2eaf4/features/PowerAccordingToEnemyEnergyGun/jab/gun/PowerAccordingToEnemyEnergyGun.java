package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class PowerAccordingToEnemyEnergyGun extends Module {

    public PowerAccordingToEnemyEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double firePower = Math.min(e.getEnergy() / 8, 3);
        bot.setFire(firePower);
    }
}