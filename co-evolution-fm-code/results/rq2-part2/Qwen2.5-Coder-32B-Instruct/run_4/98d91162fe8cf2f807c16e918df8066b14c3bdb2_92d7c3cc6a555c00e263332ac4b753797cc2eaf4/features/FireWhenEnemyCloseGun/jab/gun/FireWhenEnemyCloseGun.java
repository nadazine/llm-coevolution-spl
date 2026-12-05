package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class FireWhenEnemyCloseGun {

    public FireWhenEnemyCloseGun() {}

    public void onScannedRobot(ScannedRobotEvent e, AdvancedRobot robot) {
        if (e.getDistance() < 200) {
            robot.setFire(3);
        }
    }
}