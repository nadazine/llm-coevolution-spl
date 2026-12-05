package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public void onScannedRobot() {
        BotInfo enemy = bot.enemy;
        // Implement the DistancePowerGun logic
    }

    @Override
    public void fire() {
        // Fire with power based on enemy distance
    }
}