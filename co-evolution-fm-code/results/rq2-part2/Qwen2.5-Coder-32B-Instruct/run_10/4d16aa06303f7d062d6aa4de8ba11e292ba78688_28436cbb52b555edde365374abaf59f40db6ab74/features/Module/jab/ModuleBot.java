package jab;

import jab.module.SelectEnemy;
import jab.selectEnemy.LastScannedSelectEnemy;
import jab.selectEnemy.LeaderSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // You can set the default select enemy strategy here
        // For example:
        // selectedSelectEnemy = new ClosestSelectEnemy(this);
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
    }
}