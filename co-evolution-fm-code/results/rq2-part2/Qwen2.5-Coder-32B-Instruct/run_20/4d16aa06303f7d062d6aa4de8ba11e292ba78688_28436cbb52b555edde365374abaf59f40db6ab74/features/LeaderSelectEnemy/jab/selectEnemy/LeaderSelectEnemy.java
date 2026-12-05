package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Assuming leader selection logic is based on some criteria
        BotInfo leader = bot.getLeaderEnemy();
        if (leader != null) {
            bot.enemy = leader;
        }
    }

}