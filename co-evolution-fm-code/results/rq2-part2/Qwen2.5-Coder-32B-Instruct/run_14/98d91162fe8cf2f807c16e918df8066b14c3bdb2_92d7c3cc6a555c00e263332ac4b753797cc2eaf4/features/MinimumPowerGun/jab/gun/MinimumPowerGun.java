package jab.gun;

import jab.module.Gun;
import jab.module.BotInfo;
import robocode.ScannedRobotEvent;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(BotInfo botInfo) {
        super(botInfo);
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        fire(1);
    }
}