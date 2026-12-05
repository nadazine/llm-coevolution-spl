package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Gun;
import jab.module.BotInfo;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        BotInfo enemy = bot.botsInfo.get(e.getName());
        double firepower = enemy.energy / 25;
        bot.setTurnGunRight(bot.getHeading() - bot.getGunHeading() + e.getBearing());
        bot.fire(firepower);
    }
}