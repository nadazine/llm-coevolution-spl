package jab;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        selectedSelectEnemy = null;
    }

    public SelectEnemy selectedSelectEnemy;

    public void initialize() {
        // Example initialization based on feature selection
        if (hasFeature("LastScannedSelectEnemy")) {
            selectedSelectEnemy = new LastScannedSelectEnemy(this);
        } else if (hasFeature("LeaderSelectEnemy")) {
            selectedSelectEnemy = new LeaderSelectEnemy(this);
        } else if (hasFeature("WeakestSelectEnemy")) {
            selectedSelectEnemy = new WeakestSelectEnemy(this);
        } else if (hasFeature("StrongestSelectEnemy")) {
            selectedSelectEnemy = new StrongestSelectEnemy(this);
        }
    }

    // Assume hasFeature method exists to check if a feature is selected
    public boolean hasFeature(String featureName) {
        // Implementation depends on feature selection mechanism
        return false;
    }

}