package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;
import jab.module.Gun;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    public void fireScannedRobot(ScannedRobotEvent e) {
        ((AdvancedRobot) bot.robot).fire(1);
    }

    public void onSelectTarget() {}
}