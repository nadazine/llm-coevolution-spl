package jab.selectEnemy;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        Iterator<BotInfo> iterator = this.bot.botsInfo.values().iterator();
        BotInfo leader = null;
        double maxEnergy = 0;
        while (iterator.hasNext()) {
            BotInfo botInfo = iterator.next();
            if (!botInfo.teammate && botInfo.energy > maxEnergy) {
                leader = botInfo;
                maxEnergy = botInfo.energy;
            }
        }
        this.bot.enemy = leader;
    }
}