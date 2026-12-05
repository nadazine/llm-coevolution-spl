package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        BotInfo leader = bot.leader;
        if (leader != null) {
            bot.enemy = leader;
        } else {
            // If no leader, choose the nearest bot.
            Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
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

}