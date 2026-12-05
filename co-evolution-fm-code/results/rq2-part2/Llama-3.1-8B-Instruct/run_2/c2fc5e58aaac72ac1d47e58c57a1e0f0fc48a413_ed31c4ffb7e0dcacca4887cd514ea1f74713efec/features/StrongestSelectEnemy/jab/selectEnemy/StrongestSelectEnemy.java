package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class StrongestSelectEnemy extends SelectEnemy {
    
    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double maxHealth = 0;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && e.health > maxHealth) {
                selected = e;
                maxHealth = e.health;
            }
        }
        bot.enemy = selected;
    }
}