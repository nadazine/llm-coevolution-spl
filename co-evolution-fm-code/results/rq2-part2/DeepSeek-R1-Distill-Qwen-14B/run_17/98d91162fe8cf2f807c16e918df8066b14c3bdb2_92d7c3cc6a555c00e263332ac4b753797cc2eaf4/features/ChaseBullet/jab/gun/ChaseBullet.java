package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class ChaseBullet extends Gun {
    public ChaseBullet(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.bulletInfo != null && bot.bulletInfo.energy > 0) {
            bot.bulletInfo.x = bot.position.x;
            bot.bulletInfo.y = bot.position.y;
            bot.bulletInfo.dx = bot.enemy.position.x - bot.position.x;
            bot.bulletInfo.dy = bot.enemy.position.y - bot.position.y;
            bot.bulletInfo.speed = 10;
            super.fire();
        }
    }
}