package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class CircularTargeting extends Targeting {

    public CircularTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        for (BotInfo botInfo : bot.botsInfo.values()) {
            if (!botInfo.teammate) {
                double direction = botInfo.heading - bot.heading;
                if (direction < 0) direction += 2 * Math.PI;
                if (direction <= Math.PI / 2 || direction > 3 * Math.PI / 2) {
                    bot.targetDir = direction;
                }
            }
        }
    }
}