package jab.gun;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class GunStrategy {

    public void fire() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo normalized = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && (e.dmg < normalized == null ? Double.POSITIVE_INFINITY : (normalized != null && e.dmg < normalized.dmg ? e.dmg : normalized.dmg))) {
                normalized = e;
            }
        }
        bot.target = normalized;
    }

}