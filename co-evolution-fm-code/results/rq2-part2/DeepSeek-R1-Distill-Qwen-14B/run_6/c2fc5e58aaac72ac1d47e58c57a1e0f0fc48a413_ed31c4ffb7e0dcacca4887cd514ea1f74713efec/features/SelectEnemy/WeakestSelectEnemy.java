package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.SelectEnemy;

public class WeakestSelectEnemy extends SelectEnemy {

    public WeakestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minPower = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && (e.gunPower < minPower)) {
                selected = e;
                minPower = e.gunPower;
            }
        }
        bot.enemy = selected;
    }
}