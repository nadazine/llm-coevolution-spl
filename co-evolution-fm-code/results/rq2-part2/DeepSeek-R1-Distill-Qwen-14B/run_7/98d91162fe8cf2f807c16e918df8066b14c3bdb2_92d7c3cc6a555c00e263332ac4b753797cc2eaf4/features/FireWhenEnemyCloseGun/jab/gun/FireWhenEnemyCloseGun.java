package jab.gun;

import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {
    private double lastDistance;

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
        lastDistance = bot.radar.getDistanceToEnemy();
    }

    protected void fire() {
        double currentDistance = bot.radar.getDistanceToEnemy();
        if (currentDistance < lastDistance && currentDistance > 0) {
            gunPower = Math.min(1.0, Math.max(0.0, (1.0 - (currentDistance / bot.module.width)) * 2.0));
        } else {
            gunPower = 0.0;
        }
        lastDistance = currentDistance;
    }
}