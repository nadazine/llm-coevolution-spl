package jab;

import jab.selectEnemy.LastScannedSelectEnemy;
import jab.selectEnemy.LeaderSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Initialize with one of the available select enemy strategies
        this.selectedSelectEnemy = new WeakestSelectEnemy(this);
        // Override with any other strategy if needed
        // this.selectedSelectEnemy = new StrongestSelectEnemy(this);
        // this.selectedSelectEnemy = new LastScannedSelectEnemy(this);
        // this.selectedSelectEnemy = new LeaderSelectEnemy(this);
    }

    @Override
    public void run() {
        selectedSelectEnemy.select();
        // Additional bot logic
    }
}