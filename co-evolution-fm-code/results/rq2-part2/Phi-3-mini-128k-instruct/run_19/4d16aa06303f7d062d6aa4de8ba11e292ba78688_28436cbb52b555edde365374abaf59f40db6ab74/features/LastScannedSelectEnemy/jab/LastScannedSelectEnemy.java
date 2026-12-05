package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {"""
   Implements logic to select enemy based on the last scanned enemy which has not been targeted yet.
"""

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.targeted) { // Assuming 'targeted' is a boolean flag indicating whether the enemy has been targeted
                selected = e;
                break;
            }
        }
        bot.enemy = selected;
    }
}