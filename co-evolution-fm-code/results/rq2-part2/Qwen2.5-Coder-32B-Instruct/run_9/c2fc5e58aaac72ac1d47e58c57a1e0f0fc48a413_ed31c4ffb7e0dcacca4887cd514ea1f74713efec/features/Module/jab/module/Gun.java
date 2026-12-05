package jab.module;

public class Gun {
    protected Module bot;

    public Gun(Module bot) {
        this.bot = bot;
    }

    public void fire() {
        // default gun fire behavior
    }
}