package jab.module;

import robocode.AdvancedRobot;

public abstract class Part {

    protected Module bot;

    public Part(Module bot) {
        this.bot = bot;
    }
}