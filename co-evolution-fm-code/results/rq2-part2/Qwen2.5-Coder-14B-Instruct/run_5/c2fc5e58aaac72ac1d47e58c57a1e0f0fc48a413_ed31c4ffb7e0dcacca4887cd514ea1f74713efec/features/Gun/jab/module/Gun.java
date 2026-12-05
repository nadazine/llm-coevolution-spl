package jab.module;

public abstract class Gun {

    protected Module bot;

    public Gun(Module bot) {
        this.bot = bot;
    }

    public abstract void fire();

}