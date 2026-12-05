package jab.gun;

import jab.module.Gun;
import jab.module.BotInfo;
import robocode.ScannedRobotEvent;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(BotInfo botInfo) {
        super(botInfo);
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        double firePower = Math.min(4.0, 300 / e.getDistance());
        fire(firePower);
    }
}