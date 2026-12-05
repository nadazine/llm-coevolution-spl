package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;

public class ChaseBullet extends Module {

    private BotInfo enemy;
    private double bulletAge;

    public ChaseBullet(Module bot) {
        super(bot);
        enemy = bot.enemy;
        bulletAge = 0.0;
    }

    public void update() {
        if (enemy != null && enemy.bullet != null) {
            if (enemy.bullet.age >= 1.0) {
                bot.setDirection(enemy.bullet.direction);
                bot.setTurnRemaining(enemy.bullet.turnRemaining);
                bot.setVelocity(enemy.bullet.speed);
            }
            bulletAge = enemy.bullet.age;
        }
    }
}