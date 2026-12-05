package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Assuming that the last scanned enemy is kept in bot.lastScannedEnemy
        bot.enemy = bot.lastScannedEnemy;
    }

}