package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class PredictiveTargeting extends Targeting {
    public PredictiveTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Predict enemy movement and adjust targeting accordingly
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double predictedX = enemy.x + enemy.vx * 10;
            double predictedY = enemy.y + enemy.vy * 10;
            bot.setFocus(predictedX, predictedY);
        }
    }
}