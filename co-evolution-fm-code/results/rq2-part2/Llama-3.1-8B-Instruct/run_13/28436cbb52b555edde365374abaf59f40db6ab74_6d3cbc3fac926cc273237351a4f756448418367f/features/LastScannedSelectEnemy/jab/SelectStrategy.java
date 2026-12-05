package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class SelectStrategy extends SelectEnemy {

    public SelectStrategy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo last = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && (last == null || e.scanned > last.scanned)) {
                last = e;
            }
        }
        bot.enemy = last;
    }

}