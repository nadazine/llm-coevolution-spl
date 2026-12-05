package jab.radar;

import jab.module.BotInfo;
import jab.module.Module;

public class LeaderSelectEnemy {
    public BotInfo select(Module bot) {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo leader = null;
        double maxPower = 0;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && maxPower < e.power) {
                leader = e;
                maxPower = e.power;
            }
        }
        return leader;
    }
}