package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Implementation for MinimumPowerGun
        // Fire at minimum power to conserve energy
        // For brevity, placeholder code is shown here
        bot.fireBullet(10);
    }

}