package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {
    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Logic to select a leader enemy (can be based on score or other criteria)
        BotInfo leader = null;
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate) {
                if (leader == null || e.score > leader.score) {
                    leader = e;
                }
            }
        }
        bot.enemy = leader;
    }
}