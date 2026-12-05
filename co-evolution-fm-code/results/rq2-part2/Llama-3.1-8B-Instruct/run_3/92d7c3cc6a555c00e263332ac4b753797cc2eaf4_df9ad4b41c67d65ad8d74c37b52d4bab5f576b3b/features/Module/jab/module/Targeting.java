package jab.module;

public abstract class Targeting {

    protected Module bot;

    public Targeting(Module bot){
        super();
        this.bot = bot;
    }

    public abstract void targeting();

    public void setMetric(int metric){
        // Nothing in this case
    }
}