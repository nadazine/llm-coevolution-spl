package jab.targeting;

import java.util.Random;

import jab.module.Module;

public class RandomTargeting extends Targeting {
    private Random random;

    public RandomTargeting(Module bot) {
        super(bot);
        random = new Random();
    }

    public void target() {
        double angle = Math.toRadians(random.nextDouble() * 360);
        bot.bulletSystem.part.angle = angle;
    }
}