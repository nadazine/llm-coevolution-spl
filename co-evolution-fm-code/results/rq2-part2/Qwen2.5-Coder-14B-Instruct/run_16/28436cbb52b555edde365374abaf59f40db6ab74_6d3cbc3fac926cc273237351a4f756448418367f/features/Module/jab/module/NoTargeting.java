package jab.module;

public class NoTargeting implements Targeting {

    private Module bot;

    public NoTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implement no targeting logic
    }
}