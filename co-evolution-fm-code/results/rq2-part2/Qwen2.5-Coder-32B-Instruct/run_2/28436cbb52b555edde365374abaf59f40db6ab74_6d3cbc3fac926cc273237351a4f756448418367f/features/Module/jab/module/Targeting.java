package jab.module;

import jab.module.Module;

public abstract class Targeting implements Module {

    protected Module bot;

    public Targeting(Module bot) {
        this.bot = bot;
    }

    public abstract void target();
}