package jab.module;
import jab.module.Module;

public class NoMovement extends Module.Movement {
    @Override
    public void move() {
        // Implement the no movement strategy
    }

    @Override
    public String toString() {
        return "No Movement Strategy";
    }
}