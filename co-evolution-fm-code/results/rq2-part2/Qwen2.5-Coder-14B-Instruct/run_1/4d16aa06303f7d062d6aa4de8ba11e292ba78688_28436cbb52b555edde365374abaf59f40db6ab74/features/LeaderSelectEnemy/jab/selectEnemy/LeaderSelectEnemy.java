package jab.selectEnemy;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator= bot.botsInfo.values().iterator();
        BotInfo selected = null;
        double maxPower = Double.MIN_VALUE;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) && maxPower < e.energy) {
                selected = e;
                maxPower = e.energy;
            }
        }
        bot.enemy = selected;
    }

}