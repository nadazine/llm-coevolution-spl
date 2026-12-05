package jab.targeting;

import jab.module.BulletInfo;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;
import jab.module.Targeting;
import java.util.Random;

public class RandomTargeting extends Targeting {

    public RandomTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        Random rand = new Random();
        bot.currentTarget = bot.botsInfo.values().stream().skip(rand.nextInt(bot.botsInfo.size())).findFirst().orElse(null);
    }

}