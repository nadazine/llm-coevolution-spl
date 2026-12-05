package jab.gun;

import robocode.RobotStatus;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Implement the logic for firing power based on the bot's energy.
        double power = bot.getEnergy() / 100.0 * 3;
        bot.fire(power);
    }
}