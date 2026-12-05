package jab.module;

import jab.ModuleBot;

public abstract class Movement {
    protected ModuleBot bot;

    public Movement(ModuleBot bot) {
        this.bot = bot;
    }

    public abstract void move();
}