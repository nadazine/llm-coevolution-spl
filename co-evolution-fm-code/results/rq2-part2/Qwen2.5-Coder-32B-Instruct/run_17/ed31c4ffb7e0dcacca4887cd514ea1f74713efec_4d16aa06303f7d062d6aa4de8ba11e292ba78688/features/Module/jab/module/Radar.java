package jab.module;

import robocode.Robot;

public abstract class Radar {
    protected Module bot;

    public Radar(Module bot) {
        this.bot = bot;
    }

    public abstract void scan();

}