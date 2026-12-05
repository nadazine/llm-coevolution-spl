package jab;

import jab.movement.BasicMovement;
import jab.selectEnemy.StrongestSelectEnemy;

public class ModuleBot {
    BasicMovement movement;
    StrongestSelectEnemy selectEnemy;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.selectEnemy = new StrongestSelectEnemy(this);
    }
}