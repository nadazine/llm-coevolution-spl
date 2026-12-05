package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;

public class StrongestSelectEnemy extends SelectEnemy {

    private double maxHealth = Double.MIN_VALUE;

    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) && e.health >= maxHealth) {
                maxHealth = e.health;
                bot.enemy = e;
            }
        }
    }

}