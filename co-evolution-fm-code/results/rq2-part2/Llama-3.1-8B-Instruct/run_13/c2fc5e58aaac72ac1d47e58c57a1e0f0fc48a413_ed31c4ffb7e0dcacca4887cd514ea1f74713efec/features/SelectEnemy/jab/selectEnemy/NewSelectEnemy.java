package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class StrongestSelectEnemy extends SelectEnemy {
    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo strongest = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((!e.teammate) && (strongest == null || e.health > strongest.health)) {
                strongest = e;
            }
        }
        bot.enemy = strongest;
    }
    @Override
    public String toString() {
        return "Strongest Select Enemy Strategy";
    }
}