package jab.targeting;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public double estimateTarget(? super Object param) {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minDistance = Double.MAX_VALUE;
        BotInfo selected = null;
        double factor = 0.5;
        
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && minDistance > e.distance) {
                selected = e;
                minDistance = e.distance;
            }
        }

        double estimate = selected != null ? selected.distance * factor : 0;
        return estimate;
    }
}