package jab;

public class ModuleBot extends Module {
    SelectEnemy leaderSelectEnemy = new LeaderSelectEnemy(this);
}

class LeaderSelectEnemy extends SelectEnemy {
    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo leader = null;
        double leaderScore = Double.MIN_VALUE;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            double score = e.health / e.distance;
            if (!e.teammate && score > leaderScore) {
                leaderScore = score;
                leader = e;
            }
        }
        bot.enemy = leader;
    }
}