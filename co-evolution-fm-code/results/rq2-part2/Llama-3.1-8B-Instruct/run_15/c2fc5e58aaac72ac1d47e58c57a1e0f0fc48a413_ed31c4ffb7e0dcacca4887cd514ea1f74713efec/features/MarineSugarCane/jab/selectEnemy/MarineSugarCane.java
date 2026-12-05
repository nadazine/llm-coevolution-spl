package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class MarineSugarCane extends SelectEnemy {
    public MarineSugarCane(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        boolean hasMarine = false;
        boolean hasSugarCane = false;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && e.type == BotInfo.Type.MARINE) {
                hasMarine = true;
            } else if ((!e.teammate) && e.type == BotInfo.Type.SUGAR_CANES) {
                hasSugarCane = true;
            }
            if ((!e.teammate) && (hasMarine && hasSugarCane)) {
                selected = e;
                break;
            }
        }
        bot.enemy = selected;
    }
}