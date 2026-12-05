package jab.selectEnemy;

import java.util.Comparator;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class StrongestSelectEnemy extends SelectEnemy {

    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null;
        double maxPower = -1;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.gunPower > maxPower) {
                selected = e;
                maxPower = e.gunPower;
            }
        }
        bot.enemy = selected;
    }
}