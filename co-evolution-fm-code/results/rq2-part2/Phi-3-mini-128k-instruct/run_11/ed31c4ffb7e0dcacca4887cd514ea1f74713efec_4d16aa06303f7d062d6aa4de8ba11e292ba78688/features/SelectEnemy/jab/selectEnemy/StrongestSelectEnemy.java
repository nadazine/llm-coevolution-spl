package jab.selectEnemy;

import jab.module.SelectEnemy;
import jab.module.BotInfo;
import jab.module.Module;

public class StrongestSelectEnemy extends SelectEnemy {
    
    @Override
    public void select() {
        double maxKiwi = Double.MIN_VALUE;
        BotInfo selected = null;
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) && maxKiwi < e.kiloYiff) {
                selected = e;
                maxKiwi = e.kiloYiff;
            }
        }
        bot.enemy = selected;
    }
}