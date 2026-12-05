package jab;

import jab.selectEnemy.LastScannedSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;

public class ModuleBot {

    LastScannedSelectEnemy lastScannedSelectEnemy = new LastScannedSelectEnemy(this);
    StrongestSelectEnemy strongestSelectEnemy = new StrongestSelectEnemy(this);
    WeakestSelectEnemy weakestSelectEnemy = new WeakestSelectEnemy(this);

    // Removed imports for removed features
}