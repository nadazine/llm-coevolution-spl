package jab.gun;

import jab.module.Gun;
import robocode.*;

public class ChaseBullet extends Gun {
    @Override
    public void fire() {
        if (enemyBot != null && getDistance(enemyBot) < 500) {
            double dx = enemyBot.getX() - bot.getX();
            double dy = enemyBot.getY() - bot.getY();
            double angle = Math.atan2(dy, dx) * 180 / Math.PI;
            bot.setGunDirection(angle);
        }
        bot.fire();
    }
}