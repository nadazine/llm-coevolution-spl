package jab;

import jab.movement.BasicMovement;
import jab.selectEnemy.LastScannedSelectEnemy;

public class ModuleBot {
    BasicMovement movement;
    LastScannedSelectEnemy selectEnemy;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.selectEnemy = new LastScannedSelectEnemy(this);
    }
}