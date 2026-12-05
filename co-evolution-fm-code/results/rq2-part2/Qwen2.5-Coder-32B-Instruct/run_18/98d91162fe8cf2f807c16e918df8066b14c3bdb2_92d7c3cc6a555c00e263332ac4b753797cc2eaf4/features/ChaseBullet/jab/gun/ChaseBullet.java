package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class ChaseBullet extends Gun {

    public ChaseBullet(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        BotInfo enemy = getBotInfo(e.getName());
        if (enemy.isFiring) {
            // Logic to adjust aim based on enemy's bullet
            bot.setFire(1);
        }
    }

    @Override
    public void onTick() {
        // Additional logic if needed
    }
}