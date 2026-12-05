package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class ClosestSelectEnemy extends SelectEnemy {
    public ClosestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // this select logic is left as it is. However, we could have improved upon this during evolution.
        Iterator<BotInfo> iterator= bot.botsInfo.values().iterator();
        double minDistance = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) && minDistance > e.distance) {
                selected = e;
                minDistance = e.distance;
            }
        }
        bot.enemy = selected;
    }
}