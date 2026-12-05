package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;

public class HeadOnTargeting extends Targeting {
    public HeadOnTargeting(Module bot) {
        super(bot);
    }

    public void aim() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double dx = enemy.x - bot.x;
            double dy = enemy.y - bot.y;
            double angle = Math.toDegrees(Math.atan2(dy, dx));
            bot.gun.setAngle(angle);
        }
    }
}