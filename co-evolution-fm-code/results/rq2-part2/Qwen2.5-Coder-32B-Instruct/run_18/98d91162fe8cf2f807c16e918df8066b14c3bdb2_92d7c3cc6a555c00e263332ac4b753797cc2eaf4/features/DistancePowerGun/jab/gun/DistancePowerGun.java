package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        BotInfo enemy = getBotInfo(e.getName());
        double firePower = 500.0 / enemy.distance;
        bot.setFire(firePower);
    }

    @Override
    public void onTick() {
        // Additional logic if needed
    }
}