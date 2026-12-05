package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class SelectStrategy extends SelectEnemy {

    public SelectStrategy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo n = null; BotInfo l = null; BotInfo sp = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate)) {
                if (sp == null) {
                    sp = e;
                } else {
                    if ((sp.x + sp.width / 2) < (n == null ? e.x : (n == null ? e.x : l.x))) {
                        l = n;
                        n = sp;
                        sp = e;
                    } else if (((sp.x + sp.width / 2) - (e.x + e.width / 2)) < (n == null ? (l == null ? (e.x + e.width / 2) : l.x) : ((n == null ? (l == null ? (e.x + e.width / 2) : l.x) : n.x)))) {
                        n = sp;
                        sp = e;
                    } else {
                        sp = e;
                    }
                }
            }
        }
        bot.enemy = sp;
    }

}