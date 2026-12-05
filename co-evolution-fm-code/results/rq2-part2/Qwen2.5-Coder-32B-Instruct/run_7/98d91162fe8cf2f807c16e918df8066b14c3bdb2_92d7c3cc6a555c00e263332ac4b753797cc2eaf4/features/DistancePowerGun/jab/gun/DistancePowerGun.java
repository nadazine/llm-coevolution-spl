package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import javolution.util.FastList;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class DistancePowerGun extends Gun {

    private final double closeDistance = 100;
    private final double closeFirePower = 1;
    private final double farFirePower = 3;

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        BotInfo e = getBotInfo(event);
        if (!e.teammate) {
            double firePower = e.distance < closeDistance ? closeFirePower : farFirePower;
            bot.fire(firePower);
        }
    }
}