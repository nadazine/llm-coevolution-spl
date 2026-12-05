package jab.selectEnemy;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class SelectEnemy extends SelectEnemy {
    public SelectEnemy(Module bot) {
        super(bot);
    }

    public BotInfo select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double maxPower = Double.MIN_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && maxPower < e.power) {
                selected = e;
                maxPower = e.power;
            }
        }
        return selected;
    }
}