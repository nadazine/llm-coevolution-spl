package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PowerAccordingToEnemyEnergyGun {

    public PowerAccordingToEnemyEnergyGun() {}

    public void onScannedRobot(ScannedRobotEvent e, AdvancedRobot robot) {
        double bulletPower = Math.min(3, e.getEnergy() / 10);
        robot.setFire(bulletPower);
    }
}