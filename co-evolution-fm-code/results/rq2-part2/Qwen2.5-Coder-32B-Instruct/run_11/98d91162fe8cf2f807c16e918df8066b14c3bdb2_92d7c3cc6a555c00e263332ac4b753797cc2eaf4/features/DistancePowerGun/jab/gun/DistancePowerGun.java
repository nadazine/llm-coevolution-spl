package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class DistancePowerGun extends Module {

    public DistancePowerGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setFire(Math.min(3.0, 400.0 / e.getDistance()));
    }
}