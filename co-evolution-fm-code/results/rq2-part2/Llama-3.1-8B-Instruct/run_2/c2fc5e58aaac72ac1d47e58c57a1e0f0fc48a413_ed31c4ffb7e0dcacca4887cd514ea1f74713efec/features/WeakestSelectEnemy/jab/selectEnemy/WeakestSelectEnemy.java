package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class WeakestSelectEnemy extends SelectEnemy {
    
    public WeakestSelectEnemy(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minHealth = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && e.health < minHealth) {
                selected = e;
                minHealth = e.health;
            }
        }
        bot.enemy = selected;
    }
}