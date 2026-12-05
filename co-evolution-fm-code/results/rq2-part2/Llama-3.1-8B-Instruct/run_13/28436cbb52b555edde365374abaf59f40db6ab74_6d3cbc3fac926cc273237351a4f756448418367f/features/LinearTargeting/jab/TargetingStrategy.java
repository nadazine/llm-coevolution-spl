package jab.targeting;
import java.util.Iterator;
import jab.module.BotInfo;

public class TargetingStrategy {

    public void target() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null; BotInfo second = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate)) {
                if (second == null) {
                    second = e;
                } else {
                    if (Math.abs(second.x - e.x) > Math.abs(selected.x - e.x)) {
                        selected = second;
                        second = e;
                    } else if (Math.abs(second.x - e.x) == Math.abs(selected.x - e.x)) {
                        if (Math.abs(second.y - e.y) < Math.abs(selected.y - e.y)) {
                            selected = second;
                            second = e;
                        }
                        if (Math.abs(second.y - e.y) == Math.abs(selected.y - e.y)) {
                            if (e.distance < selected.distance) {
                                selected = e;
                            }
                        }
                    } else {
                        selected = e;
                    }
                    second = null;
                }
            }
        }
        bot.target = selected;
    }

}