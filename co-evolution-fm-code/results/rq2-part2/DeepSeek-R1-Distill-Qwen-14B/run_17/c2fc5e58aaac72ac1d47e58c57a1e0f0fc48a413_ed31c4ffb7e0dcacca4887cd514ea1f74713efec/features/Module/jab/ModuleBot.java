package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    
    public ModuleBot() {
        // Flexible selection of SelectEnemy based on configuration
        if (hasFeature("ClosestSelectEnemy")) {
            selectedSelectEnemy = new ClosestSelectEnemy(this);
        } else if (hasFeature("WeakestSelectEnemy")) {
            selectedSelectEnemy = new WeakestSelectEnemy(this);
        } else if (hasFeature("StrongestSelectEnemy")) {
            selectedSelectEnemy = new StrongestSelectEnemy(this);
        }
    }
}