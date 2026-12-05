package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class SelectStrategy extends SelectEnemy {

    public SelectStrategy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo leader = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && (leader == null || e.health > leader.health)) {
                leader = e;
            }
        }
        bot.enemy = leader;
    }

}