package jab.gun;

import jab.module.Gun;
import jab.module.BotInfo;
import robocode.ScannedRobotEvent;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(BotInfo botInfo) {
        super(botInfo);
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        double firePower = Math.max(1.0, botInfo.getEnergy() / 10);
        fire(firePower);
    }
}