package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(Gun bot) {
        super(bot);
    }

    @Override
    public void fire() {
        if (bot.enemy != null) {
            double power = Math.min(1, bot.getEnergy() / 3);
            bot.setFireBullet(power);
        }
    }
}