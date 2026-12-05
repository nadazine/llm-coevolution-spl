package jab.selectEnemy;

import java.util.Comparator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        bot.enemy = bot.botsInfo.values().stream()
            .filter(e -> !e.teammate)
            .max(Comparator.comparingDouble(e -> e.distance))
            .orElse(null);
    }

}