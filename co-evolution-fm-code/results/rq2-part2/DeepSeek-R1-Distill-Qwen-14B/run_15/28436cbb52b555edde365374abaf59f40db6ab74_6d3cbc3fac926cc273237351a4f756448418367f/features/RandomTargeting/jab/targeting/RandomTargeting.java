package jab.targeting;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class RandomTargeting extends Targeting {
    private Module bot;

    public RandomTargeting(Module bot) {
        super(bot);
        this.bot = bot;
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        int count = 0;
        BotInfo selected = null;

        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate) {
                count++;
                if (count % 5 == 0) {
                    selected = e;
                    break;
                }
            }
        }

        if (selected == null) {
            selected = bot.botsInfo.values().iterator().next();
        }

        bot.enemy = selected;
    }
}