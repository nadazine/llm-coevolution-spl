package jab.selectEnemy;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class ClosestSelectEnemy extends SelectEnemy {

    public ClosestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null;
        double minDistance = Double.MAX_VALUE;

        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && minDistance > e.distance) {
                selected = e;
                minDistance = e.distance;
            }
        }
        bot.enemy = selected;
    }
}