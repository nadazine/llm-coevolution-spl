package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class AreaTargeting extends Targeting {

    public AreaTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        for (BotInfo botInfo : bot.botsInfo.values()) {
            if (!botInfo.teammate && botInfo.distance < 100) {
                bot.targetDir = botInfo.heading;
                bot.targetVel = botInfo.vel;
            }
        }
    }
}