package jab.module;

import jab.module.SelectEnemy;
import jab.module.BotInfo;
import java.util.Iterator;

public class StrongestSelectEnemy extends SelectEnemy {

    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double maxEnergy = Double.MIN_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && maxEnergy < e.energy) {
                selected = e;
                maxEnergy = e.energy;
            }
        }
        bot.enemy = selected;
    }

}