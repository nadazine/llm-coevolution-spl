package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Module bot) {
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
        double power = Math.min(getEnergy(), 3);
        fire(power);
    }
}