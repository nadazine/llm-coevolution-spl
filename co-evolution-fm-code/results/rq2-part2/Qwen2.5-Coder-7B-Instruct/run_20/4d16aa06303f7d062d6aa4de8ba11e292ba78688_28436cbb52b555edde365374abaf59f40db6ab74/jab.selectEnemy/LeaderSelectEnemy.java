package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

class LeaderSelectEnemy implements SelectEnemy {

    private Module bot;

    public LeaderSelectEnemy(Module bot) {
        this.bot = bot;
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo leader = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate) {
                if (leader == null || e.health < leader.health) {
                    leader = e;
                }
            }
        }
        bot.enemy = leader;
    }
}