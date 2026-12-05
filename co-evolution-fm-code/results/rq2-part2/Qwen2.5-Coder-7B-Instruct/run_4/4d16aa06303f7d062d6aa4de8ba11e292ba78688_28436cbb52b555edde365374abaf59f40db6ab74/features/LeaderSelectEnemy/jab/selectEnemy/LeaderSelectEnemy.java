package jab.selectEnemy;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo leader = bot;
        double maxPower = 0;

        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.power > maxPower) {
                leader = e;
                maxPower = e.power;
            }
        }

        bot.enemy = leader;
    }
}

// Associated ModuleBot.java in features/LeaderSelectEnemy/jab
package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LeaderSelectEnemy(this);
}