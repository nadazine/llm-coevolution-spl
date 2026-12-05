package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class PredictiveTargeting extends Targeting {

    public PredictiveTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        for (BotInfo botInfo : bot.botsInfo.values()) {
            if (!botInfo.teammate) {
                bot.targetVel = botInfo.vel;
            }
        }
    }
}