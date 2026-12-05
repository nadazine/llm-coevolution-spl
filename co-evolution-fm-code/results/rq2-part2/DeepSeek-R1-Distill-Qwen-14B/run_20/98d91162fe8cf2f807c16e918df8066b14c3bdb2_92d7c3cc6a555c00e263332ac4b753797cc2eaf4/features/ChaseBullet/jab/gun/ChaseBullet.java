package jab.gun;

import jab.module.Module;

public class ChaseBullet extends Gun {
    private double bulletSpeed = 15;

    public ChaseBullet(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.radar.getEnemies().size() > 0) {
            double enemyX = bot.radar.getClosestEnemy().x;
            double enemyY = bot.radar.getClosestEnemy().y;
            double bulletX = bot.x + Math.cos(Math.toRadians(bot.heading)) * bulletSpeed;
            double bulletY = bot.y + Math.sin(Math.toRadians(bot.heading)) * bulletSpeed;
            // Additional logic to set bullet direction
            super.fire();
        }
    }
}