package jab.gun;

import jab.module.Module;

public class MinimumPowerGun extends Gun {
    private Module bot;

    public MinimumPowerGun(Module bot) {
        super(bot);
        this.bot = bot;
    }

    public void fire() {
        bot.bullets.putUserBullet(this, bot.gameInfo.minPower);
    }
}