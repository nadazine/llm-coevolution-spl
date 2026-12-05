package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class PatternMatching extends Targeting {

    public PatternMatching(Module bot) {
        super(bot);
    }

    public void target() {
        for (BotInfo botInfo : bot.botsInfo.values()) {
            if (!botInfo.teammate) {
                // Implement general pattern matching logic here
                if (botInfo.health >= 80) {
                    bot.targetDir = botInfo.heading;
                    bot.targetVel = botInfo.vel;
                }
            }
        }
    }
}