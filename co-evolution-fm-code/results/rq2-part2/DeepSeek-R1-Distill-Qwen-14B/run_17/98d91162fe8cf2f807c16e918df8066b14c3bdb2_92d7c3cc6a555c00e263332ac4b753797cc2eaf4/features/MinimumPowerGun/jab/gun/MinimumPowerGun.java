package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class MinimumPowerGun extends Gun {
    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.bulletInfo != null && bot.bulletInfo.energy > 0) {
            bot.bulletInfo.power = 10;
            super.fire();
        }
    }
}