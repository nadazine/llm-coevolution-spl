package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;

public class WeakestSelectEnemy extends SelectEnemy {

    private double minHealth = Double.MAX_VALUE;

    public WeakestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) && e.health <= minHealth) {
                minHealth = e.health;
                bot.enemy = e;
            }
        }
    }

}