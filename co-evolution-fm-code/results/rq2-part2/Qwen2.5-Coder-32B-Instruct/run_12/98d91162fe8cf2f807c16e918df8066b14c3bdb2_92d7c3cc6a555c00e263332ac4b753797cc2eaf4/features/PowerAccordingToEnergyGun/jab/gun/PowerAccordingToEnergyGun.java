package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double firepower = bot.getEnergy() / 25;
        bot.setTurnGunRight(bot.getHeading() - bot.getGunHeading() + e.getBearing());
        bot.fire(firepower);
    }
}