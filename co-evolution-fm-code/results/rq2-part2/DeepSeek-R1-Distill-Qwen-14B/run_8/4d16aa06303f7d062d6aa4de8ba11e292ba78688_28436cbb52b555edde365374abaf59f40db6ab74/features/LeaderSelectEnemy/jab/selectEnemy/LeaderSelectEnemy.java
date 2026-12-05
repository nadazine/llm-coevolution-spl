package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;

public class LeaderSelectEnemy extends SelectEnemy {
    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        BotInfo leader = bot.getInfo(getClass().getSimpleName());
        if (leader != null) {
            bot.enemy = leader;
        }
    }
}