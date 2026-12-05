package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    public void onScannedRobot() {
        BotInfo enemy = bot.enemy;
        // Implement the MinimumPowerGun logic
    }

    @Override
    public void fire() {
        // Fire with minimum power
    }
}