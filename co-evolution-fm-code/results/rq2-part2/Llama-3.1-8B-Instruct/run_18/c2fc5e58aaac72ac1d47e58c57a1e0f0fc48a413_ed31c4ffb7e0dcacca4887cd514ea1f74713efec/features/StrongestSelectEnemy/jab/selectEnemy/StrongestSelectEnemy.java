package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;

public class StrongestSelectEnemy extends SelectEnemy {

    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        BotInfo selected = null;
        for (BotInfo e : bot.botsInfo.values()) {
            if ((! e.teammate) && (!selected || e.health < selected.health)) {
                selected = e;
            }
        }
        bot.enemy = selected;
    }

}