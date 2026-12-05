package jab.module;

public abstract class Radar extends Part {
    public Radar(Module bot) {
        super(bot);
    }

    public abstract void performRadar();
}