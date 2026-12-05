package jab;

import jab.movement.BasicMovement;
import jab.selectEnemy.LeaderSelectEnemy;

public class ModuleBot {
    BasicMovement movement;
    LeaderSelectEnemy selectEnemy;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.selectEnemy = new LeaderSelectEnemy(this);
    }
}