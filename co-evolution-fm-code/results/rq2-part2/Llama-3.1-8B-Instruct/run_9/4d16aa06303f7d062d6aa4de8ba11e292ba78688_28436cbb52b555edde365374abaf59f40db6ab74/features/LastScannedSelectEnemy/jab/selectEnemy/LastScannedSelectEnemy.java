package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        BotInfo selected = bot.lastScannedBot;
        bot.enemy = selected;
    }

}