package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate && e.lastScanned > 0) {
                bot.enemy = e;
                return;
            }
        }
        bot.enemy = null;
    }

}