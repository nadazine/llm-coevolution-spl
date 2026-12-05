package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        BotInfo enemy = getBotInfo(e.getName());
        double firePower = Math.min(enemy.energy / 10, 3);
        bot.setFire(firePower);
    }

    @Override
    public void onTick() {
        // Additional logic if needed
    }
}