package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class GuessFactorTargeting extends SelectEnemy {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void select() {
        // Placeholder for conjectural logic based on enemy energy and movement
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double bestFactor = Double.MIN_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && bestFactor < e.power / e.distance) {
                selected = e;
                bestFactor = e.power / e.distance;
            }
        }
        bot.enemy = selected;
    }

}