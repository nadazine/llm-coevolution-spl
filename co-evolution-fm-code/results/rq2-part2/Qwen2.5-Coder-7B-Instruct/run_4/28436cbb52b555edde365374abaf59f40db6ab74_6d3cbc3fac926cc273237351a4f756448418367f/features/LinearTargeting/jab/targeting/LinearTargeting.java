package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class LinearTargeting extends Targeting {

    public LinearTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        for (BotInfo botInfo : bot.botsInfo.values()) {
            if (!botInfo.teammate) {
                bot.targetDir = botInfo.heading;
                bot.targetVel = botInfo.vel;
            }
        }
    }
}