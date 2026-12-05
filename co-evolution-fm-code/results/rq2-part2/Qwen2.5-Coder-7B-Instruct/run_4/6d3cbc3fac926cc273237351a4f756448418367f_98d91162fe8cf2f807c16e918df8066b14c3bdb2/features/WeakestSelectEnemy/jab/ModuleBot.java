package jab;

import jab.movement.BasicMovement;
import jab.selectEnemy.WeakestSelectEnemy;

public class ModuleBot {
    BasicMovement movement;
    WeakestSelectEnemy selectEnemy;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.selectEnemy = new WeakestSelectEnemy(this);
    }
}