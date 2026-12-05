package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

class LeaderSelectEnemy extends SelectEnemy {
    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo leader = null;
        double highestPower = 0;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.power > highestPower) {
                leader = e;
                highestPower = e.power;
            }
        }
        bot.enemy = leader;
    }
}