package jab.lastScanned;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {
    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public BotInfo select() {
        return bot.lastScannedEnemy;
    }
}