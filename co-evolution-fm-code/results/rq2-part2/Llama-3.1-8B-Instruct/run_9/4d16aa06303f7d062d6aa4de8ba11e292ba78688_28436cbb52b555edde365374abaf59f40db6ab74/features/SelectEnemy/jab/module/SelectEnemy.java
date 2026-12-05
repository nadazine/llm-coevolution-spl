package jab.module;

public abstract class SelectEnemy {

    private Module bot;

    public SelectEnemy(Module bot) {
        this.bot = bot;
    }

    public abstract void select();

}