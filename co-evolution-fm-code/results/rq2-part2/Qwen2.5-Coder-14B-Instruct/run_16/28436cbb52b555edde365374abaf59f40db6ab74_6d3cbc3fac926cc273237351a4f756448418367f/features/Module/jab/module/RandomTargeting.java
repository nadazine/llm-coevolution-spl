package jab.module;

public class RandomTargeting implements Targeting {

    private Module bot;

    public RandomTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implement random targeting logic
    }
}