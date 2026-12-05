package jab.module;

public class CircularTargeting implements Targeting {

    private Module bot;

    public CircularTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implement circular targeting logic
    }
}