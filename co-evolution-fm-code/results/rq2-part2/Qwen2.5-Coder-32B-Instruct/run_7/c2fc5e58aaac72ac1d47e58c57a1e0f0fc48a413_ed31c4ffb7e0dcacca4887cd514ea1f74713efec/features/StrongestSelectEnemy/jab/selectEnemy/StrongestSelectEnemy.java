package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class StrongestSelectEnemy extends SelectEnemy {

    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double maxDistance = Double.MIN_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) && maxDistance < e.distance) {
                selected = e;
                maxDistance = e.distance;
            }
        }
        bot.enemy = selected;
    }
}