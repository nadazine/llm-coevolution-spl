package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class GuessFactorTargeting extends SelectEnemy {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void select() {
        // implementing the 'GuessFactorTargeting'
        Iterator<BotInfo> iterator= bot.botsInfo.values().iterator();
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) && e.distance == some_value) // any specific logic for selecting a jab based on factor
            {
                selected = e;
            }
        }
        bot.enemy = selected;
    }

    public static void main(String[] args) {
    }
}