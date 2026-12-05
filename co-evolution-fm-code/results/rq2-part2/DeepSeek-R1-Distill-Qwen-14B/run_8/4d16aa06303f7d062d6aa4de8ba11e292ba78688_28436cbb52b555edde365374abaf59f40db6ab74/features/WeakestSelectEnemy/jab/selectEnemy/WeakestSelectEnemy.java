package jab.selectEnemy;

import jab.module.BotInfo;
import java.util.Iterator;

public class WeakestSelectEnemy extends SelectEnemy {

    public WeakestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo weakest = null;
        double minRadar = Double.MAX_VALUE;

        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.radar < minRadar) {
                weakest = e;
                minRadar = e.radar;
            }
        }

        bot.enemy = weakest;
    }
}