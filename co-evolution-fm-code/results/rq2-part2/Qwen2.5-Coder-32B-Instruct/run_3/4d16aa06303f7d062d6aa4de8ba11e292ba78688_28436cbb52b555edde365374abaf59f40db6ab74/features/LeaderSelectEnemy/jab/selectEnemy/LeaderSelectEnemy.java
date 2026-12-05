package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Example logic to select the leader enemy
        BotInfo selected = null;
        for (BotInfo e: bot.botsInfo.values()) {
            if (!e.teammate && (selected == null || e.energy > selected.energy)) {
                selected = e;
            }
        }
        bot.enemy = selected;
    }

}