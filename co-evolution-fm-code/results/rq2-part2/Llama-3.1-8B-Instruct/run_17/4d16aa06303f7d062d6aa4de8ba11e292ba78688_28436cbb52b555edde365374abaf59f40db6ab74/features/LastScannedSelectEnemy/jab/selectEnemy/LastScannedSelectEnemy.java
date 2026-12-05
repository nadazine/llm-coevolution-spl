package jab.selectEnemy;

import java.util.Comparator;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import java.util.Arrays;
import java.util.Optional;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Optional<BotInfo> maxAndNoneTeam = bot.botsInfo.values().stream().filter(e -> ! e.teammate).max(Comparator.comparingDouble(BotInfo::getDistance));
        bot.enemy = maxAndNoneTeam.get();
    }
}