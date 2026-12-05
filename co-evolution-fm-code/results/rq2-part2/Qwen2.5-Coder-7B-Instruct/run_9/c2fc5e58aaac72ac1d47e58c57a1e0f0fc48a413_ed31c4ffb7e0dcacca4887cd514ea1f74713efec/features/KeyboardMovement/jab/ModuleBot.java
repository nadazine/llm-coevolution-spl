package jab;

public class ModuleBot extends Module {
    Movement noMovement = new NoMovement();

    public void move() {
        noMovement.move();
    }
}