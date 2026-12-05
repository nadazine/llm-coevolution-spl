package jab;

import jab.selectEnemy.LastScannedSelectEnemy;
import jab.selectEnemy.LeaderSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Example selection. Replace with appropriate logic.
        if (/* condition for LastScannedSelectEnemy */) {
            selectedSelectEnemy = new LastScannedSelectEnemy(this);
        } else if (/* condition for LeaderSelectEnemy */) {
            selectedSelectEnemy = new LeaderSelectEnemy(this);
        } else {
            // Default to LastScannedSelectEnemy if no condition is met
            selectedSelectEnemy = new LastScannedSelectEnemy(this);
        }
    }

    // Additional methods and fields...
}