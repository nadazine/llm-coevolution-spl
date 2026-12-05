package jab.gun;

import jab.module.Gun;
import robocode.AdvancedRobot;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void run() {
        while (true) {
            execute();
        }
    }

    @Override
    public void onScannedRobot() {
        double power = Math.min(bot.getEnergy(), 3);
        bot.fire(power);
    }
}