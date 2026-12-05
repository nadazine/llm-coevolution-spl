package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        BotInfo selected = null;
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate) {
                selected = e;
                break;
            }
        }
        bot.enemy = selected;
    }

}