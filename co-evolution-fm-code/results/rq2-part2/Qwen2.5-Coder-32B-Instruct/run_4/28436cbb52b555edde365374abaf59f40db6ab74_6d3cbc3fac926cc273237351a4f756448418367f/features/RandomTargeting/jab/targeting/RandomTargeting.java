package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

import java.util.Random;

public class RandomTargeting extends Targeting {

    private Random random = new Random();

    public RandomTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implementation for Random Targeting
        int randomIndex = random.nextInt(bot.getEnemies().size());
        bot.setEnemy(bot.getEnemies().get(randomIndex));
    }

}