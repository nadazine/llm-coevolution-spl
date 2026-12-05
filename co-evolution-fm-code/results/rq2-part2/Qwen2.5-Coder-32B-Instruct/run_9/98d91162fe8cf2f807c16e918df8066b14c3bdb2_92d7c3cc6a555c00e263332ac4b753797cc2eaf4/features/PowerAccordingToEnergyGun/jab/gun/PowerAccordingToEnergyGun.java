package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void execute() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = Math.min(3.0, bot.getEnergy() / 30);
            bot.setFire(power);
        }
    }
}