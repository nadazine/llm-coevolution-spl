package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Assuming default instantiation of SelectEnemy as LastScannedSelectEnemy
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
    }

    // Update constructor to accept the type of SelectEnemy
    public ModuleBot(SelectEnemy selectEnemy) {
        selectedSelectEnemy = selectEnemy;
    }
}