package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;
import jab.module.Gun;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public void fireScannedRobot(ScannedRobotEvent e) {
        double power = Math.max(1, 400 / e.getDistance());
        ((AdvancedRobot) bot.robot).fire(power);
    }

    public void onSelectTarget() {}
}