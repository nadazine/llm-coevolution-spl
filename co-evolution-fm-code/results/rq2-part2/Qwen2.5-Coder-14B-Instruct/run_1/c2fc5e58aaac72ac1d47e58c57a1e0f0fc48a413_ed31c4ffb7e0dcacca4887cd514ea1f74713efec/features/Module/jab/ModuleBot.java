package jab;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement movement = new KeyboardMovement(this);
    Gun gun = new MaximumPowerGun(this);

    public ModuleBot() {
        super();
    }

    public void run() {
        movement.move();
        selectedSelectEnemy.select();
        gun.fire();
    }
}