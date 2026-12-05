package jab.selectEnemy;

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
        BotInfo strongest = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && (strongest == null || e.energy > strongest.energy)) {
                strongest = e;
            }
        }
        bot.enemy = strongest;
    }
}