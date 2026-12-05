package jab.selectEnemy;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.selectEnemy.StrongestSelectEnemy;

public class StrongestSelectEnemy extends SelectEnemy {
    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (selected == null || e.strength > selected.strength) {
                selected = e;
            }
        }
        bot.enemy = selected;
    }
}

// Additional modifications to existing classes to reflect new structure, e.g., update references if needed.