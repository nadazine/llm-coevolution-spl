package jab;
import jab.movement.*;
import jab.module.Module;

public class ModuleBot extends Module {
    Movement movementStrategy;
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        movementStrategy = new BasicWallsMovement();
        selectedSelectEnemy = new AngularTargeting(this);
    }

    public void updateMovementStrategy(Movement strategy) {
        movementStrategy = strategy;
    }

    public void move() {
        movementStrategy.move();
    }

    public void selectEnemy() {
        selectedSelectEnemy.select();
    }
}