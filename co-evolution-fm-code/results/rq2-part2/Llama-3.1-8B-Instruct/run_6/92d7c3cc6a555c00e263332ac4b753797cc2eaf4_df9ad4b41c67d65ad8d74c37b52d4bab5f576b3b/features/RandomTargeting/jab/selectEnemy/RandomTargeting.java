package jab.selectEnemy; import java.util.Iterator; import jab.module.BotInfo; import jab.module.Module; import jab.module.SelectEnemy; public class RandomTargeting extends SelectEnemy {
    public RandomTargeting(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minDistance = Double.MAX_VALUE;
        BotInfo selected = null;
        int index = (int) (Math.random() * bot.botsInfo.size());
        int i = 0;
        while (iterator.hasNext() && i != index) {
            iterator.next();
            i++;
        }
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && i != index) {
                selected = e;
                minDistance = e.distance;
                i++;
            } else if ((e.teammate) && i == index) {
                i++;
            } else if ((e.fraction > 0.5) && i != index) {
                i++;
                continue;
            } else {
                i++;
            }
        }
        bot.enemy = selected;
    }
}