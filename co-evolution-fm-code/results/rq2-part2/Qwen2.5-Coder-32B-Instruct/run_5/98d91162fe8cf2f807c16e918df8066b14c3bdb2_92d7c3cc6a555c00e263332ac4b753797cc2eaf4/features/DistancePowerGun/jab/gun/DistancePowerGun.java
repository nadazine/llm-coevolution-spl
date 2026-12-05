package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(Module bot) {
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
        double distance = e.getDistance();
        double power = 1 - (distance / 800);
        fire(power);
    }
}