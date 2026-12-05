package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {
    private static final double THRESHOLD = 50; // Assuming bot width is 50

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null && enemy.distance < THRESHOLD) {
            bot.fire();
        }
    }
}