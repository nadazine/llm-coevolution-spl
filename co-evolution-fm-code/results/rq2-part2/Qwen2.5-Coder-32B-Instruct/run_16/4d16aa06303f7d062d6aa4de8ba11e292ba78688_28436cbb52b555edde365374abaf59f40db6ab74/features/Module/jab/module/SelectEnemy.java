package jab.module;

import robocode.AdvancedRobot;

public abstract class SelectEnemy {

    protected Module bot;

    public SelectEnemy(Module bot) {
        this.bot = bot;
    }

    public abstract void select();
}