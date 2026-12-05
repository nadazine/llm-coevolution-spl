package jab.module;

public abstract class Movement extends Part {

    public Movement(Module bot) {
        super(bot);
    }

    public abstract void move();

}