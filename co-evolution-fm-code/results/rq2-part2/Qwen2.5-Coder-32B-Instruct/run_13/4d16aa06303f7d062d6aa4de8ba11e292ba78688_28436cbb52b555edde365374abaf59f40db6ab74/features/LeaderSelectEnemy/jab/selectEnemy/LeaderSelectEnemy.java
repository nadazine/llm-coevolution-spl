package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import java.util.Iterator;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Assuming that the leader enemy based on some criteria is selected
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo leader = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && (leader == null || e.energy > leader.energy)) {
                leader = e;
            }
        }
        bot.enemy = leader;
    }

}