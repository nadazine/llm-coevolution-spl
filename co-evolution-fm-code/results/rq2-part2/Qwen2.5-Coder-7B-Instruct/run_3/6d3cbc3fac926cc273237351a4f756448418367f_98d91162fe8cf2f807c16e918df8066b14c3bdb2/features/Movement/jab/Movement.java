package jab;

import jab.module.Module;

public abstract class Movement {
    protected Module bot;

    public Movement(Module bot) {
        this.bot = bot;
    }

    public abstract void move();
}