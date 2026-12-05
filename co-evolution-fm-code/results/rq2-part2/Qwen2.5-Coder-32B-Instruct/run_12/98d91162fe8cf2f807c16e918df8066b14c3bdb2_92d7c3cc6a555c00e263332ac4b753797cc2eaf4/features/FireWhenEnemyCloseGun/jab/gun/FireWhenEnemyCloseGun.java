package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double firepower = 1.0;
        if (e.getDistance() < 300) {
            firepower = Math.min(3.0, bot.getEnergy() - 0.1);
        }
        bot.setTurnGunRight(bot.getHeading() - bot.getGunHeading() + e.getBearing());
        bot.fire(firepower);
    }
}