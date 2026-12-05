package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Assuming there is a logic to determine the leader enemy
        BotInfo leader = bot.getLeaderEnemy();
        if (leader != null && !leader.teammate) {
            bot.enemy = leader;
        }
    }

}