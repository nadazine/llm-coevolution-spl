package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null && enemy.distance < 200) { // Example distance threshold
            bot.setFire(3); // Fire with a power of 3 when enemy is close
        }
    }
}