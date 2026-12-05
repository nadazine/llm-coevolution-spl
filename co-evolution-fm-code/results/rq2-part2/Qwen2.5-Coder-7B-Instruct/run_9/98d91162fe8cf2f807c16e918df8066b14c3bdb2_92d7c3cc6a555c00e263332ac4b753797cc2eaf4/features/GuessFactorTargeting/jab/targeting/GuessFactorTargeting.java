package jab.targeting;

import jab.module.BotInfo;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {
    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        double guessFactor = Math.random() * 1.5 + 0.5; // Random factor between 0.5 and 2.0
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minDistance = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && minDistance > e.distance * guessFactor) {
                selected = e;
                minDistance = e.distance * guessFactor;
            }
        }
        bot.enemy = selected;
    }
}