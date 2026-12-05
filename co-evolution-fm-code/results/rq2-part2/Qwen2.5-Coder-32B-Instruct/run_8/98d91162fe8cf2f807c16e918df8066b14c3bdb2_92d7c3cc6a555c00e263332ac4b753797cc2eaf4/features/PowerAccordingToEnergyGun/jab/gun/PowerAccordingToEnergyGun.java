package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    public void onScannedRobot() {
        BotInfo enemy = bot.enemy;
        // Implement the PowerAccordingToEnergyGun logic
    }

    @Override
    public void fire() {
        // Fire with power based on energy
    }
}