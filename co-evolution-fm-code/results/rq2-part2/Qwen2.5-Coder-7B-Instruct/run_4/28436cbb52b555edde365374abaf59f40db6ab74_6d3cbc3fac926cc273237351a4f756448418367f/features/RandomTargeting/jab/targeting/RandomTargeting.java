package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

import java.util.Random;

public class RandomTargeting extends Targeting {

    private Random random = new Random();

    public RandomTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        bot.targetDir = 2 * Math.PI * random.nextDouble();
        bot.targetVel = 10 * (random.nextDouble() - 0.5);
    }
}