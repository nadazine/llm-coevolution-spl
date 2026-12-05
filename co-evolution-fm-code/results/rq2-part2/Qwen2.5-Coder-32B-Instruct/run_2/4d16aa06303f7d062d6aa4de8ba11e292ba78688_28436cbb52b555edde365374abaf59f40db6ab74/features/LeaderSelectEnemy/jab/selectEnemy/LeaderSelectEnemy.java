package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Select the leader enemy (most energy)
        BotInfo leader = null;
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate && (leader == null || e.energy > leader.energy)) {
                leader = e;
            }
        }
        bot.enemy = leader;
    }

}