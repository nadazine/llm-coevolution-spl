package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
    Movement movement = new BasicWallsMovement();

    public void setMovement(Movement movement) {
        this.movement = movement;
    }

    public void move() {
        movement.move();
    }
}