package jab.module;

import jab.bot.Bot;

public abstract class SelectEnemy {
    protected Bot bot;

    public SelectEnemy(Bot bot) {
        this.bot = bot;
    }

    public abstract void select();
}