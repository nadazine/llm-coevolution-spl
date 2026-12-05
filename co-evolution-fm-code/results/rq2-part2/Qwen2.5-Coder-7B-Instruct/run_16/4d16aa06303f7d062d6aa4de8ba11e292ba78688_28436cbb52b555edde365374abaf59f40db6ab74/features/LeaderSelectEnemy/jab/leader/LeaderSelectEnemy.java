package jab.leader;

import jab.module.BotInfo;
import jab.module.SelectEnemy;

import java.util.Iterator;

public class LeaderSelectEnemy extends SelectEnemy {
    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && (selected == null || e.turnsSinceLastBullet < selected.turnsSinceLastBullet)) {
                selected = e;
            }
        }
        bot.enemy = selected;
    }
}