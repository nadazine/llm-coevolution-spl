package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Module bot) {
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
        if (distance < 200) {
            fire(3);
        }
    }
}