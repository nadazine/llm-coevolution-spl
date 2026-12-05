package jab.targeting;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Radar;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Radar radar, BotInfo bot) {
        super(radar, bot);
    }

    @Override
    public void target() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double maxFactor = 0;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.factor > maxFactor) {
                selected = e;
                maxFactor = e.factor;
            }
        }
        bot.enemy = selected;
    }
}