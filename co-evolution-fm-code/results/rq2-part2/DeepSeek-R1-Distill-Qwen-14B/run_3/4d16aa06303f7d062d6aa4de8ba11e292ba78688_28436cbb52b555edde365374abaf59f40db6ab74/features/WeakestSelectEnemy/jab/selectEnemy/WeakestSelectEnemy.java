package jab.selectEnemy;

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
        BotInfo weakest = null;
        int minPower = Integer.MAX_VALUE;
        
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.gunPower < minPower) {
                minPower = e.gunPower;
                weakest = e;
            }
        }
        
        bot.enemy = weakest;
    }
}