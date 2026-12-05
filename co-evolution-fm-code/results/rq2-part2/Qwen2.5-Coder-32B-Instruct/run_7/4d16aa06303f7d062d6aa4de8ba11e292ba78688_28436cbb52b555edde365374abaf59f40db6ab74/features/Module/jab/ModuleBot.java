package jab;

import jab.module.SelectEnemy;
import jab.selectEnemy.LastScannedSelectEnemy; // Import new feature
import jab.selectEnemy.LeaderSelectEnemy;   // Import new feature
// import jab.selectEnemy.ClosestSelectEnemy; // Removed import
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Initialize with the new features
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
        // selectedSelectEnemy = new ClosestSelectEnemy(this); // Removed initialization
        // Add other SelectEnemy options as needed
    }
}