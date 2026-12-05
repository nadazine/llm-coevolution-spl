package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Movement selectedMovement = new KeyboardMovement(this);
    
    public ModuleBot() {
        selectedSelectEnemy = new ClosestSelectEnemy(this);
    }
}