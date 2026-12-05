package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;

public class Strongest extends SelectEnemy {

    public Strongest(Module bot) {
        super(bot);
    }

    public void select() {
        bot.enemy = bot.botsInfo.values().stream().filter(x->! x.teammate).max((x, y) -> x.health-y.health).orElse(null);
    }

}