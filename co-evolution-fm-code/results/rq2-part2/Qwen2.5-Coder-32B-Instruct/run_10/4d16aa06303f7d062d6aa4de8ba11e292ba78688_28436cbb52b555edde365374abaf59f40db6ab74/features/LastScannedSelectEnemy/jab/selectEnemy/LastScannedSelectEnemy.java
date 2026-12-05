package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {
    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        BotInfo lastScanned = null;
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate && (lastScanned == null || e.lastScannedTime > lastScanned.lastScannedTime)) {
                lastScanned = e;
            }
        }
        bot.enemy = lastScanned;
    }
}