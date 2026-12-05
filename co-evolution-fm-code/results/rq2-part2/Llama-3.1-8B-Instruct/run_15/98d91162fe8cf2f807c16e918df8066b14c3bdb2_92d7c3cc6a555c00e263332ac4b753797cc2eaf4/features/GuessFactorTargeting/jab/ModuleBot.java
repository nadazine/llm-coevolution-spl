package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    GuessFactorTargeting selectedGuessFactorTargeting = new GuessFactorTargeting(this);
}


class GuessFactorTargeting extends SelectEnemy {
    
    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minDistance = Double.MAX_VALUE;
        double minGuessFactor = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && (minDistance > e.distance) && (minGuessFactor > e.guessFactor)) {
                selected = e;
                minDistance = e.distance;
                minGuessFactor = e.guessFactor;
            }
        }
        bot.enemy = selected;
    }
}