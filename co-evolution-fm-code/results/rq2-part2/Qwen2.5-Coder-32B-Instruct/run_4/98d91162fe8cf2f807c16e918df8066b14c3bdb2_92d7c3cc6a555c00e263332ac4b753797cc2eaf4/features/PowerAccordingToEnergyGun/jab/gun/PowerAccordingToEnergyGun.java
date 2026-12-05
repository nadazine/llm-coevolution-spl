package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PowerAccordingToEnergyGun {

    public PowerAccordingToEnergyGun() {}

    public void onScannedRobot(ScannedRobotEvent e, AdvancedRobot robot) {
        double bulletPower = Math.min(3, robot.getEnergy() / 10);
        robot.setFire(bulletPower);
    }
}