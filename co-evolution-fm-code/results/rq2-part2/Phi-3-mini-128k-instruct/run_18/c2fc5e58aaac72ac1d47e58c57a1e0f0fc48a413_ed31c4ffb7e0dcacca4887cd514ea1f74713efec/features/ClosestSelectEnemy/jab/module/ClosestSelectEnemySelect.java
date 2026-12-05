package features.ClosestSelectEnemy.jab.module;

import jab.module.BotInfo;
import jab.module.SelectEnemy;

/**
 * Selects the closest enemy bot by calculating the distance.
 */
public class ClosestSelectEnemySelect extends SelectEnemy {

    public ClosestSelectEnemySelect(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null;
        double minDistance = Double.MAX_VALUE;

        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.distance < minDistance) {
                selected = e;
                minDistance = e.distance;
            }
        }
        bot.target = selected;
    }
}