package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {
    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.bulletInfo != null && bot.bulletInfo.energy > 0) {
            bot.bulletInfo.power = (int)(bot.energy * 100);
            super.fire();
        }
    }
}