package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;

public class PredictiveTargeting extends Targeting {
    public PredictiveTargeting(Module bot) {
        super(bot);
    }

    public void aim() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double predictedX = enemy.x + enemy.vx * 10;
            double predictedY = enemy.y + enemy.vy * 10;
            double dx = predictedX - bot.x;
            double dy = predictedY - bot.y;
            bot.gun.setAngle(Math.toDegrees(Math.atan2(dy, dx)));
        }
    }
}