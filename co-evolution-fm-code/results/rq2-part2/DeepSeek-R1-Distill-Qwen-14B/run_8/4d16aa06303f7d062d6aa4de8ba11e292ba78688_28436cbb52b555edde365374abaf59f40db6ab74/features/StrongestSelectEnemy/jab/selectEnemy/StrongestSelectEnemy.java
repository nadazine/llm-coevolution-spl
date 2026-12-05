package jab.selectEnemy;

import jab.module.BotInfo;
import java.util.Iterator;

public class StrongestSelectEnemy extends SelectEnemy {

    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo strongest = null;
        double maxPower = 0;

        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && e.radar > maxPower) {
                strongest = e;
                maxPower = e.radar;
            }
        }

        bot.enemy = strongest;
    }
}