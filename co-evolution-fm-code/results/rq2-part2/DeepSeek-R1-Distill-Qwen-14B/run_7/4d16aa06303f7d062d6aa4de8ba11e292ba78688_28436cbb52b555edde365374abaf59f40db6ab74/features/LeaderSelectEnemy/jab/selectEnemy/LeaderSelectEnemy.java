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
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null;
        double maxScore = -1;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate) {
                double score = e.health + e.velocity;
                if (score > maxScore) {
                    selected = e;
                    maxScore = score;
                }
            }
        }
        bot.enemy = selected;
    }
}