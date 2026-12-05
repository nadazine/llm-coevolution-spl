package jab.module;

public abstract class Radar {
    protected Module bot;

    public Radar(Module bot) {
        this.bot = bot;
    }

    public abstract void update();
}