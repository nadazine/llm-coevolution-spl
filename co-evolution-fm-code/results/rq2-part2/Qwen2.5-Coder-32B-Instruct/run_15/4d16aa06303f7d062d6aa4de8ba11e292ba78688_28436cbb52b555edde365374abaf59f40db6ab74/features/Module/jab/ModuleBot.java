package jab;

import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Example selection of one of the new SelectEnemy implementations
        selectedSelectEnemy = new LeaderSelectEnemy(this);
        // Alternatively, you can use:
        // selectedSelectEnemy = new LastScannedSelectEnemy(this);
    }
}