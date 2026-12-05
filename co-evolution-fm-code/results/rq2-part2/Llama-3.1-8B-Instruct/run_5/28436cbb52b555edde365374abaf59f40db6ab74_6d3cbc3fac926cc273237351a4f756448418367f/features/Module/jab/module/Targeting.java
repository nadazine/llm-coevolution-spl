package jab.module;

public abstract class Targeting {

    public abstract void target();

    public void accept(Visitor v) {
        v.visit(this);
    }

    public static abstract class Visitor {

        public abstract void visit(Targeting t);
    }
}