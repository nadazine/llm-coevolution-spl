package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class MaximumPowerGun extends Gun {
    public MaximumPowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.bulletInfo != null && bot.bulletInfo.energy > 0) {
            bot.bulletInfo.power = bot.bulletInfo.maxPower;
            super.fire();
        }
    }
}