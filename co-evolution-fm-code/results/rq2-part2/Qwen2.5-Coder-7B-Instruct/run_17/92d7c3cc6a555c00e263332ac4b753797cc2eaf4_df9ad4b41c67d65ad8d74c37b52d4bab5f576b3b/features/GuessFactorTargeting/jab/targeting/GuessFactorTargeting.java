package jab.targeting;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class GuessFactorTargeting implements Targeting {

    private Module bot;

    public GuessFactorTargeting(Module bot) {
        this.bot = bot;
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double maxGuess = 0;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo botInfo = iterator.next();
            if ((!botInfo.teammate) && maxGuess < botInfo.expectedGuess) {
                selected = botInfo;
                maxGuess = botInfo.expectedGuess;
            }
        }
        bot.enemy = selected;
    }

}