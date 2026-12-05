package jab.module;

import java.util.Iterator;

public abstract class SelectEnemy {

    protected Module bot;

    public SelectEnemy(Module bot) {
        this.bot = bot;
    }

public abstract void select() ;

}