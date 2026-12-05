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
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((e.team.equals(bot.team)) && (!e.teammate)) {
                selected = e;
                break;
            }
        }
        bot.enemy = selected;
    }

}