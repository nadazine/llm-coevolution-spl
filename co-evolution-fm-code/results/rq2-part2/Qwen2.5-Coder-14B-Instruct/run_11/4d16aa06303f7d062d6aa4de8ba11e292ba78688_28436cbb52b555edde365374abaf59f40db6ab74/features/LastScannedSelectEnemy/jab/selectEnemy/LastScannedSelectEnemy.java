package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Assuming the last scanned enemy is stored in BotInfo
        bot.enemy = bot.lastScannedEnemy;
    }

}

// The associated ModuleBot.java in features/LastScannedSelectEnemy/jab
package jab;

import jab.selectEnemy.LastScannedSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
}