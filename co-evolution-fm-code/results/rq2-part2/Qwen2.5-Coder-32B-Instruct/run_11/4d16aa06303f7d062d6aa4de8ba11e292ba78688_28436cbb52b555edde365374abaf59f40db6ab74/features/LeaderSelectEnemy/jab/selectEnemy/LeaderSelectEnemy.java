package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Comparator;
import java.util.Optional;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Optional<BotInfo> leader = bot.botsInfo.values().stream()
            .filter(e -> !e.teammate)
            .max(Comparator.comparingInt(e -> e.setLevel(bot)));
        leader.ifPresent(enemy -> bot.enemy = enemy);
    }

}