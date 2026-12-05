package jab.selectEnemy;

import java.util.Comparator;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import java.util.Arrays;
import java.util.Optional;

public class ClosestSelectEnemy extends SelectEnemy {

    public ClosestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minDistance = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && minDistance > e.distance()) {
                selected = e;
                minDistance = e.distance();
            }
        }
        bot.enemy = selected;
    }
}