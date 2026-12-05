package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import javolution.util.FastList;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        BotInfo e = getBotInfo(event);
        if (!e.teammate) {
            double firePower = bot.getEnergy() * 0.4; // Scaled within the range of 0.1 to 3
            bot.fire(firePower);
        }
    }
}