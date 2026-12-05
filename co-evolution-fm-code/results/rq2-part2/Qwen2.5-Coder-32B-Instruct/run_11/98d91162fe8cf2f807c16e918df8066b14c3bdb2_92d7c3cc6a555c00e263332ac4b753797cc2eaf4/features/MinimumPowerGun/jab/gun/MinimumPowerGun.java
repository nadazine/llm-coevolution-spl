package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class MinimumPowerGun extends Module {

    public MinimumPowerGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setFire(0.1);
    }
}