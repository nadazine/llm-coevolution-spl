package jab.module;

public class Movement {
    protected Module bot;

    public Movement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // default movement behavior
    }
}