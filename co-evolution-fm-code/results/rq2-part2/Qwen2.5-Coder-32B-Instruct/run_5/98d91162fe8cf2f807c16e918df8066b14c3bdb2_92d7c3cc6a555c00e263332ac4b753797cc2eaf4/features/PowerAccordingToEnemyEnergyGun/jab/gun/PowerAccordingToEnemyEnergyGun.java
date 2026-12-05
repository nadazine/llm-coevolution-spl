package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    @Override
    public void run() {
        while (true) {
            execute();
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double enemyEnergy = e.getEnergy();
        double power = Math.min(enemyEnergy, 3);
        fire(power);
    }
}