package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class DistancePowerGun {

    public DistancePowerGun() {}

    public void onScannedRobot(ScannedRobotEvent e, AdvancedRobot robot) {
        double distance = e.getDistance();
        double bulletPower = Math.min(3, Math.max(0.1, (400 - distance) / 125));
        robot.setFire(bulletPower);
    }
}