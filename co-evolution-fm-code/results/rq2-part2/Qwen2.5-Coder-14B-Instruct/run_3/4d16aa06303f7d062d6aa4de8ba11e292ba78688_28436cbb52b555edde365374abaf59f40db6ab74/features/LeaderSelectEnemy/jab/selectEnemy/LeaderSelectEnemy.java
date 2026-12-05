package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Assuming a leader is defined by a specific condition, e.g., by distance or health
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo leader = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate) {
                if (leader == null || e.distance < leader.distance) {
                    leader = e;
                }
            }
        }
        bot.enemy = leader;
    }

}