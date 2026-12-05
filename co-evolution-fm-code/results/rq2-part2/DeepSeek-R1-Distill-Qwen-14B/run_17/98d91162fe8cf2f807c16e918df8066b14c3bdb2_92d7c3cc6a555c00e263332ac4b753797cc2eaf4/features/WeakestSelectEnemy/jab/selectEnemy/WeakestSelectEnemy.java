package jab.selectEnemy;

import java.util.Comparator;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class WeakestSelectEnemy extends SelectEnemy {

    public WeakestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null;
        double minEnergy = Double.MAX_VALUE;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.energy < minEnergy) {
                selected = e;
                minEnergy = e.energy;
            }
        }
        bot.enemy = selected;
    }
}