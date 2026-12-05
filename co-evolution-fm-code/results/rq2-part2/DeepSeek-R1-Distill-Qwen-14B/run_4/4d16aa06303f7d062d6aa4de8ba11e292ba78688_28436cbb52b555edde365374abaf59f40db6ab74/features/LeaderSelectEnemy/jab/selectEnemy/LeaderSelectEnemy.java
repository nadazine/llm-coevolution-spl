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
        BotInfo leader = null;
        int maxScore = -1;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate) {
                int score = e.getScore() != null ? e.getScore() : 0;
                if (score > maxScore) {
                    leader = e;
                    maxScore = score;
                }
            }
        }
        bot.enemy = leader;
    }
}