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
        BotInfo leader = null;
        double maxPower = Double.MIN_VALUE;
        while (iterator.hasNext()) {
            BotInfo botInfo = iterator.next();
            if (!botInfo.teammate && botInfo.power > maxPower) {
                leader = botInfo;
                maxPower = botInfo.power;
            }
        }
        bot.enemy = leader;
    }

}