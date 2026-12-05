package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);

    public ModuleBot() {
        // Initialize other modules as needed
    }
}