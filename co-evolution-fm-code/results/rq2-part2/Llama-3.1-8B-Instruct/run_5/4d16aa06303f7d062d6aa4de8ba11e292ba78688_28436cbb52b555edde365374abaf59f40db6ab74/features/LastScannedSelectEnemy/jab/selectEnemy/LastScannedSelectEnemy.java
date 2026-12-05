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
        //eventually check the last scanned bot
        iterator = bot.lastScannedBots.values().iterator();
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && (bot.enemy == null || e.id == bot.enemy.id)) {
                bot.enemy = e;
                break;
            }
        }
    }

}