package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Gun gun) {
        super(gun);
    }

    @Override
    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null && enemy.distance < 150) {
            bot.setFire(1);
        }
    }
}