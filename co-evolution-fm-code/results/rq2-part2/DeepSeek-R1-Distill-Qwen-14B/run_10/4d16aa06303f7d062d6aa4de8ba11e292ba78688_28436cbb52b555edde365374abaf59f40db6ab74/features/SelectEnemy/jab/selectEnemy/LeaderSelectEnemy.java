package jab.selectEnemy;

import java.util.ArrayList;
import java.util.List;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        List<BotInfo> teammates = new ArrayList<>(bot.myTeammates.values());
        if (teammates.isEmpty()) {
            return;
        }
        BotInfo leader = teammates.get(0);
        for (BotInfo teammate : teammates) {
            if (teammate.rank > leader.rank) {
                leader = teammate;
            }
        }
        bot.enemy = leader;
    }
}