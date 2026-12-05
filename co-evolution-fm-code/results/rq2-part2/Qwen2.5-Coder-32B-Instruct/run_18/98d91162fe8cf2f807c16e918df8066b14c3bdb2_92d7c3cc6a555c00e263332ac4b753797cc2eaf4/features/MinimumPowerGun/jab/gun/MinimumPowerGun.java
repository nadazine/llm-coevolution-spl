package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        BotInfo enemy = getBotInfo(e.getName());
        bot.setFire(0.1);
    }

    @Override
    public void onTick() {
        // Additional logic if needed
    }
}