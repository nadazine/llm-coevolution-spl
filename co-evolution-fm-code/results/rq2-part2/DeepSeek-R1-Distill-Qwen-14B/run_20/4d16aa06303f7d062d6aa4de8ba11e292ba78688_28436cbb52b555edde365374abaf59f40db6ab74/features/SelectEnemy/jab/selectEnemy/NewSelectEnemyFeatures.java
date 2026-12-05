package jab.selectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        if (bot.lastScannedEnemy != null) {
            bot.enemy = bot.lastScannedEnemy;
        }
    }
}

package jab.selectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo leader = null;
        double maxPower = 0;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.totalBulletDamage > maxPower) {
                leader = e;
                maxPower = e.totalBulletDamage;
            }
        }
        bot.enemy = leader;
    }
}