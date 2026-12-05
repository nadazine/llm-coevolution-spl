package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
    SelectEnemy leaderSelectEnemy = new LeaderSelectEnemy(this);
}

abstract class SelectEnemy {
    Module bot;
    SelectEnemy(Module bot) {
        this.bot = bot;
    }
    abstract void select();
}

abstract class Weapon {
    Module bot;
    Weapon(Module bot) {
        this.bot = bot;
    }
}

abstract class ModuleModule {
    Module bot;
    ModuleModule(Module bot) {
        this.bot = bot;
    }
}

class LastScannedSelectEnemy extends SelectEnemy {
    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        bot.enemy = bot.lastScannedEnemy;
    }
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