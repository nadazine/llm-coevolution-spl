package jab.targeting;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void targeting() {
        Iterator<BotInfo> iterator= bot.botsInfo.values().iterator();
        double guessFactor = 0;
        BotInfo selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) && guessFactor < e.distance) {
                guessFactor = e.distance;
                selected = e;
            }
        }
        bot.enemy = selected;
    }

}