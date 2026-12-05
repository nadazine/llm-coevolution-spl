package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    public void fireScannedRobot(ScannedRobotEvent e) {
        double power = Math.min(((AdvancedRobot) bot.robot).getEnergy(), 3);
        ((AdvancedRobot) bot.robot).fire(power);
    }

    public void onSelectTarget() {}
}