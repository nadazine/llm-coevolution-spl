package jab.selectEnemy;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class ClosestSelectEnemy extends SelectEnemy {
    public ClosestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minDistance = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo enemy = iterator.next();
            if ((! enemy.teammate) && minDistance > enemy.distance) {
                selected = enemy;
                minDistance = enemy.distance;
            }
        }
        bot.enemy = selected;
    }
}

package jab.selectEnemy;
import jab.module.Module;
import jab.SelectEnemy;

public class SelectedSelectEnemy extends SelectEnemy {
    public SelectedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Method implementation specific to the 'Selected' variant
    }
}

package jab.StrongestSelectEnemy;
import jab.Module;
import jab.selectEnemy.SelectEnemy;

public class StrongestSelectEnemy extends SelectEnemy {
    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Method implementation specific to the 'Strongest' variant
    }
}