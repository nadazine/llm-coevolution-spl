package jab;

public class ModuleBot extends Module {
    Movement selectedMovement = null;
    SelectEnemy selectedSelectEnemy = null;

    public ModuleBot() {
        // Initialize with default movement and select enemy
        selectedMovement = new NoMovement();
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
    }

    public void setMovement(Movement movement) {
        selectedMovement = movement;
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        selectedSelectEnemy = selectEnemy;
    }

    public void controlBot() {
        selectedMovement.move();
        selectedSelectEnemy.select();
    }
}