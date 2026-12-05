package jab.gun;

import jab.module.Gun;
import jab.module.BotInfo;
import robocode.ScannedRobotEvent;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(BotInfo botInfo) {
        super(botInfo);
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        double firePower = Math.max(1.0, e.getEnergy() / 10);
        fire(firePower);
    }
}