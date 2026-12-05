package jab.selectEnemy; import java.util.Iterator; import jab.module.BotInfo; import jab.module.Module; import jab.module.SelectEnemy; public class GuessFactorTargeting extends SelectEnemy {
    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minDistance = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && minDistance > e.distance && e.fraction <= 0.5) {
                selected = e;
                minDistance = e.distance;
            }
        }
        bot.enemy = selected;
    }
}