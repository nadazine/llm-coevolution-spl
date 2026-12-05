package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    public void fireScannedRobot(ScannedRobotEvent e) {
        if (e.getDistance() < 200) {
            ((AdvancedRobot) bot.robot).fire(3);
        }
    }

    public void onSelectTarget() {}
}