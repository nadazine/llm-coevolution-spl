package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {
    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Implementation for LeaderSelectEnemy
        // This is a placeholder implementation
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo leader = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.isLeader) {
                leader = e;
                break;
            }
        }
        bot.enemy = leader;
    }
}