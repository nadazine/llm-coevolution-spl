package jab.gun;

import jab.module.Gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {
    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    protected void fire() {
        if (bot.enemy != null) {
            double enemyEnergyRatio = bot.enemy.energy / (bot.module.width + bot.enemy.width);
            gunPower = Math.min(1.0, Math.max(0.0, enemyEnergyRatio * 2.0));
        } else {
            gunPower = 0.0;
        }
    }
}