package jab.selectEnemy;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = this.bot.botsInfo.values().iterator();
        if (iterator.hasNext()) {
            BotInfo botInfo = iterator.next();
            if (!botInfo.teammate) {
                this.bot.enemy = botInfo;
            }
        }
    }
}