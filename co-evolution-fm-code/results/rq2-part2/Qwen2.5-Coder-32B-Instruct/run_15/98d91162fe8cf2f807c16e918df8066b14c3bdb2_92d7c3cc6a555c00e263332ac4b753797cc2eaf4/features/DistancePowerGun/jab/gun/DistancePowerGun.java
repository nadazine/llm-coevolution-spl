package jab.gun;

import jab.module.Gun;
import robocode.AdvancedRobot;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(AdvancedRobot bot) {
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
        double power = Math.max(0.1, 400 / bot.getDistance(bot.getEnemy()));
        bot.fire(power);
    }
}