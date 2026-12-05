package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Logic to select the last scanned enemy
        // For example:
        BotInfo lastScanned = null;
        long lastScanTime = 0;
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate && e.scanTime > lastScanTime) {
                lastScanned = e;
                lastScanTime = e.scanTime;
            }
        }
        bot.enemy = lastScanned;
    }

}