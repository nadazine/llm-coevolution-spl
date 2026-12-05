package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    private BotInfo lastScanned; 

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        lastScanned = bot.lastScannedRobot;
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        double minDistance = Double.MAX_VALUE;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && minDistance > e.distance) {
                selected = e;
                minDistance = e.distance;
            }
            else if (!e.teammate && e == lastScanned) {
                selected = lastScanned;
                minDistance = e.distance;
            }
        }
        bot.enemy = selected;
    }

    public BotInfo lastScanned() {
        return this.lastScanned;
    }

}