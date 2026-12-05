package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Assuming the leader enemy is stored in BotInfo
        bot.enemy = bot.leaderEnemy;
    }

}

// The associated ModuleBot.java in features/LeaderSelectEnemy/jab
package jab;

import jab.selectEnemy.LeaderSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LeaderSelectEnemy(this);
}