package jab.targeting;
import java.util.Iterator;
import jab.module.BotInfo;

public class TargetingStrategy {

    public void target() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo headOn = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && (headOn == null || (e.x + e.width / 2) < (headOn.x + headOn.width / 2))) {
                headOn = e;
            }
        }
        bot.target = headOn;
    }

}