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

// Update the associated ModuleBot.java in features/ClosestSelectEnemy/jab
package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
}