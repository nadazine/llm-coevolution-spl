package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Adjust the instantiation based on the requirement of the feature model
        // For demonstration, selecting the most recent feature
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
    }
}