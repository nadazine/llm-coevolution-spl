package jab.module;

public class Radar {
    protected Module bot;

    public Radar(Module bot) {
        this.bot = bot;
    }

    public void scan() {
        // default radar scan behavior
    }
}