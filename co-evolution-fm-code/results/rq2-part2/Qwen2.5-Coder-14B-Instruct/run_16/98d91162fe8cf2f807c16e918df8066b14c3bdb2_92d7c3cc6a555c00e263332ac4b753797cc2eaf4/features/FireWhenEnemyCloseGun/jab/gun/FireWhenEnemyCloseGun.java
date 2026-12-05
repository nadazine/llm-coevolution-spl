package jab.gun;

import jab.module.Gun;
import jab.module.Module;
import jab.module.BulletInfoEnemy;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        if (bot.enemy.distance < 100) {
            bot.gun.fire();
        }
    }

}