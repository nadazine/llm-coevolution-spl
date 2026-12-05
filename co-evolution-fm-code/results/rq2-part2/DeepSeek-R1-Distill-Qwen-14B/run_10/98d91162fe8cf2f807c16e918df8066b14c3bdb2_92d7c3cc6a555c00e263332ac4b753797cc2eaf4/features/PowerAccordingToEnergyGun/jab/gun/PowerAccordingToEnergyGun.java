package jab.gun;

import jab.module.Module;

public class PowerAccordingToEnergyGun extends Gun {
    private Module bot;

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
        this.bot = bot;
    }

    public void fire() {
        if (bot.gameInfo.enemies.size() > 0) {
            double energy = bot.gameInfo.energy;
            bot.bullets.putUserBullet(this, energy);
        }
    }
}