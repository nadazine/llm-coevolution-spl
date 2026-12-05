package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {
    private static final double ENEMY_ENERGY_THRESHOLD = 30;

    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null && enemy.energy > ENEMY_ENERGY_THRESHOLD) {
            bot.fire(100);
        } else {
            bot.fire(50);
        }
    }
}