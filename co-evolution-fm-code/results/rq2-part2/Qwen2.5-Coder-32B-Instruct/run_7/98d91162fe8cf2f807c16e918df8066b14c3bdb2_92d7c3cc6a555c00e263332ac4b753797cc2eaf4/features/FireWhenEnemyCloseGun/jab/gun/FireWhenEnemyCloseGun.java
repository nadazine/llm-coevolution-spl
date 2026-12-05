package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import javolution.util.FastList;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {

    private final double firingRange = 200;

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        BotInfo e = getBotInfo(event);
        if (!e.teammate && e.distance < firingRange) {
            bot.fire(bot.getEnergy());
        }
    }
}