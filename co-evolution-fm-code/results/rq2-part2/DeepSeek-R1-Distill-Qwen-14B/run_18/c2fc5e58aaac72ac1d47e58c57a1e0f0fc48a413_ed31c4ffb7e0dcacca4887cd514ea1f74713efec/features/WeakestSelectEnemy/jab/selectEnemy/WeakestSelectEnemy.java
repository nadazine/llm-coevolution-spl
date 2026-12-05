package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class WeakestSelectEnemy extends SelectEnemy {

    public WeakestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minStrength = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && minStrength > e.strength) {
                selected = e;
                minStrength = e.strength;
            }
        }
        bot.enemy = selected;
    }

}