package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement selectedMovement = new KeyboardMovement(this);
    Gun selectedGun = new MaximumPowerGun(this);

    public ModuleBot() {
        // Constructor initialization
    }

}