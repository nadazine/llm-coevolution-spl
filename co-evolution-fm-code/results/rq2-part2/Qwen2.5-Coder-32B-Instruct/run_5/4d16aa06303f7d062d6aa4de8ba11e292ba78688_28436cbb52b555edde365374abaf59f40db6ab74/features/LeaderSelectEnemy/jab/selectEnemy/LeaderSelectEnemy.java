package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Logic to select the leader enemy (most advanced or detected as leader)
        // Placeholder for now
        bot.enemy = null; // Placeholder implementation
    }

}