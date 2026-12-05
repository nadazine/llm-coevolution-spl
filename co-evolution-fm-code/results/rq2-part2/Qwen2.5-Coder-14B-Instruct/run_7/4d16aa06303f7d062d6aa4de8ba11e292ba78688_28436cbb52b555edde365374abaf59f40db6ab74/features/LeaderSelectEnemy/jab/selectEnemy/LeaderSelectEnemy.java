package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null;
        double maxEnergy = Double.MIN_VALUE;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && maxEnergy < e.energy) {
                selected = e;
                maxEnergy = e.energy;
            }
        }
        bot.enemy = selected;
    }

}