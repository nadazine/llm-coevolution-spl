package jab.gun;

import jab.module.Module;

public class FireWhenEnemyCloseGun extends Gun {
    private double triggerDistance = 100;

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.radar.getEnemies().size() > 0 && bot.radar.getClosestEnemy().distance < triggerDistance) {
            super.fire();
        }
    }
}