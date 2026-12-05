package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Select the last scanned enemy
        BotInfo lastScanned = null;
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate && (lastScanned == null || e.scanTime > lastScanned.scanTime)) {
                lastScanned = e;
            }
        }
        bot.enemy = lastScanned;
    }

}