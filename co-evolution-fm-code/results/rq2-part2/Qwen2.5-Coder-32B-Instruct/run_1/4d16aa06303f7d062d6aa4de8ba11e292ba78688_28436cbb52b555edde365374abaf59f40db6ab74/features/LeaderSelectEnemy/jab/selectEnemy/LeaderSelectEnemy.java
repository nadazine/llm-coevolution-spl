package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        BotInfo leader = null;
        double maxEnergy = -1;
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate && e.energy > maxEnergy) {
                leader = e;
                maxEnergy = e.energy;
            }
        }
        bot.enemy = leader;
    }

}