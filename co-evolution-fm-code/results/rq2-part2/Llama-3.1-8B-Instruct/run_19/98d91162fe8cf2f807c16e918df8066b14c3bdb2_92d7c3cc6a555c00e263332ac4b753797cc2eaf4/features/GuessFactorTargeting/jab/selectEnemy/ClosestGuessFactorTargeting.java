package jab.selectEnemy;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class ClosestGuessFactorTargeting extends SelectEnemy {

    public ClosestGuessFactorTargeting(Module bot, Radar radar) {
        super(bot);
        this.radar=radar;
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minDistance = Double.MAX_VALUE;
        double minGuessFactor = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) && minDistance > e.distance && minGuessFactor > e.guessFactor) {
                selected = e;
                minDistance = e.distance;
                minGuessFactor = e.guessFactor;
            }
        }
        bot.enemy = selected;
    }

}