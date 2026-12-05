package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(Module bot) {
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
        fire(0.1);
    }
}