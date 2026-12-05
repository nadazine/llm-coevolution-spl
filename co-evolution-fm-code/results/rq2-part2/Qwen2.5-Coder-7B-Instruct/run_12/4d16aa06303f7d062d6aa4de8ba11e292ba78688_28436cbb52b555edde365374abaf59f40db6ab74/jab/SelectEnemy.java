package jab;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public abstract class SelectEnemy {

    protected Module bot;
    private BotInfo lastScanned;

    public SelectEnemy(Module bot) {
        this.bot = bot;
    }

    public abstract void select();

    public void updateLastScanned() {
        Iterator<BotInfo> iterator = this.bot.botsInfo.values().iterator();
        if (iterator.hasNext()) {
            BotInfo botInfo = iterator.next();
            if (!botInfo.teammate && (lastScanned == null || botInfo.distance < lastScanned.distance)) {
                lastScanned = botInfo;
                this.bot.enemy = lastScanned;
            }
        }
    }
}