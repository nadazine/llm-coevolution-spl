package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {
    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Assuming 'Leader' is determined based on the highest score
        BotInfo leader = null;
        double highestScore = -1;
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate && e.score > highestScore) {
                leader = e;
                highestScore = e.score;
            }
        }
        bot.enemy = leader;
    }
}