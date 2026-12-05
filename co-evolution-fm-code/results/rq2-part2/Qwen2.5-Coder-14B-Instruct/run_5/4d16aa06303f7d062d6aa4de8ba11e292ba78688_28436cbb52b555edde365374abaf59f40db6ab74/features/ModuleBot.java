package jab;

public class ModuleBot extends Module {

    public ModuleBot(String[] args) {
        super(args);
    }

    public SelectEnemy selectedSelectEnemy;

    // New constructor for LastScannedSelectEnemy
    public void initLastScannedSelectEnemy() {
        selectedSelectEnemy = new jab.selectEnemy.LastScannedSelectEnemy(this);
    }

    // New constructor for LeaderSelectEnemy
    public void initLeaderSelectEnemy() {
        selectedSelectEnemy = new jab.selectEnemy.LeaderSelectEnemy(this);
    }

    // Original methods for other selections remain unchanged
}