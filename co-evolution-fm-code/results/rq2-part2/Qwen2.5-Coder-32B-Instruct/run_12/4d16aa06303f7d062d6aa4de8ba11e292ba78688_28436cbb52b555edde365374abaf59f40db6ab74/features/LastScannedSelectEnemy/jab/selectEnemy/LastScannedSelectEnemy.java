package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Assuming lastScannedBot is updated in some other part of the code
        BotInfo lastScannedBot = bot.lastScannedBot;
        if (lastScannedBot != null && !lastScannedBot.teammate) {
            bot.enemy = lastScannedBot;
        }
    }

}