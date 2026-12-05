package jab.targeting;

import java.util.Random;

public class RandomTargeting implements Targeting {

    private Module bot;
    private Random random = new Random();

    public RandomTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implementation for RandomTargeting
    }
}