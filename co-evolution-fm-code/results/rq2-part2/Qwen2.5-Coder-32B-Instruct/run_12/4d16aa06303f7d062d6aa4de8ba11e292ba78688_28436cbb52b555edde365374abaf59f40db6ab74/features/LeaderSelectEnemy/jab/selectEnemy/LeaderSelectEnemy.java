package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Assuming leaderBot is defined and updated in some other part of the code
        BotInfo leaderBot = bot.leaderBot;
        if (leaderBot != null && !leaderBot.teammate) {
            bot.enemy = leaderBot;
        }
    }

}