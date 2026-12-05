package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        BotInfo lastScanned = bot.getLastScannedEnemy();
        if (lastScanned != null && !lastScanned.teammate) {
            bot.enemy = lastScanned;
        }
    }

}