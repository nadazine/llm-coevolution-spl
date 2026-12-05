package jab;

import jab.selectEnemy.AreaTargeting;
import jab.movement.AreaTargeting;

public class ModuleBot {
    AreaTargeting targetingStrategy;
    Movement movementStrategy;

    public ModuleBot() {
        targetingStrategy = new AreaTargeting();
        movementStrategy = new BasicWallsMovement();
    }

    public void move() {
        movementStrategy.move();
    }

    public void target() {
        targetingStrategy.getTarget();
    }
}