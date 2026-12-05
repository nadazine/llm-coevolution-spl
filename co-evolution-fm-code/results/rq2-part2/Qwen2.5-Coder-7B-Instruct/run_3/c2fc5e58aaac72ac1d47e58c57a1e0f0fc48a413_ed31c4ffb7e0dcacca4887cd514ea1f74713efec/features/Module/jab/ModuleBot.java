package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Movement selectedMovement;
    Gun selectedGun;

    public ModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.selectedMovement = new KeyboardMovement(this);
        this.selectedGun = new MouseClickGun(this);
    }

    public void update() {
        selectedSelectEnemy.select();
        selectedMovement.move();
        selectedGun.fire();
    }
}