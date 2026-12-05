package jab.leadership;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class LeaderSelectEnemy extends Module {
    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public BotInfo select() {
        BotInfo leader = null;
        double maxPower = Double.MIN_VALUE;
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (e.power > maxPower) {
                leader = e;
                maxPower = e.power;
            }
        }
        return leader;
    }
}