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
        if (bot.lastScannedBot != null) {
            select(bot.lastScannedBot);
        }
    }

    public void select(BotInfo enemy) {
        bot.enemy = enemy;
    }

}