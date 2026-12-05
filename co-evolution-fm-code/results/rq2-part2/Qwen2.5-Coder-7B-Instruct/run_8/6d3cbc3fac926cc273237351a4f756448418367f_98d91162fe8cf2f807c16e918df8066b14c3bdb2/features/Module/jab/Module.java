package jab.module;

public abstract class Module {
    private MovementStrategy movementStrategy;

    public Module(MovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public void move() {
        movementStrategy.move(this);
    }
}