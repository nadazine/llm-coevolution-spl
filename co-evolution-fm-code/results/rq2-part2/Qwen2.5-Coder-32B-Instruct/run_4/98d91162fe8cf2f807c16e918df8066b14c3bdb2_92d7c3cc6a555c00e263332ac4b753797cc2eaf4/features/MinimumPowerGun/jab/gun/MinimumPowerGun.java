package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class MinimumPowerGun {

    public MinimumPowerGun() {}

    public void onScannedRobot(ScannedRobotEvent e, AdvancedRobot robot) {
        robot.setFire(0.1);
    }
}