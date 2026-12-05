package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import javolution.util.FastList;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class MinimumPowerGun extends Gun {

    private final double minimumFirePower = 0.1;

    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        BotInfo e = getBotInfo(event);
        if (!e.teammate) {
            bot.fire(minimumFirePower);
        }
    }
}