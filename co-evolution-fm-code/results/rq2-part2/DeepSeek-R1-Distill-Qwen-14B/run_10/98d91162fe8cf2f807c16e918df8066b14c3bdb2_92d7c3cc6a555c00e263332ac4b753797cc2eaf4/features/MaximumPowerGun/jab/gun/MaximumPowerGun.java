package jab.gun;

import jab.module.Module;

public class MaximumPowerGun extends Gun {
    private Module bot;

    public MaximumPowerGun(Module bot) {
        super(bot);
        this.bot = bot;
    }

    public void fire() {
        bot.bullets.putUserBullet(this, bot.gameInfo.maxPower);
    }
}