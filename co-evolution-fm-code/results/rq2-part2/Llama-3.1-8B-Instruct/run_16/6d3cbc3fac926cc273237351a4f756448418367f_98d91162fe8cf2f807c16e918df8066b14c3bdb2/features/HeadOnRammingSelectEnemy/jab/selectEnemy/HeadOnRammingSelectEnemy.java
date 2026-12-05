package jab.selectEnemy;

public class HeadOnRammingSelectEnemy extends SelectEnemy {

    public HeadOnRammingSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Select the closest enemy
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