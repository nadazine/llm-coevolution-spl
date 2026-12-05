package jab;

import jab.module.Module;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {

    public ModuleBot() {
    }

    SelectEnemy selectedSelectEnemy = new NextEnemyStackSelect(botsInfo);

    SelectEnemy selectNextEnemy = new HeadOnRammingSelectEnemy(this);
    SelectEnemy selectClosestEnemy = new ClosestSelectEnemy(this);
    SelectEnemy selectWeakestEnemy = new WeakestSelectEnemy(this);
    SelectEnemy selectStrongestEnemy = new StrongestSelectEnemy(this);
    SelectEnemy selectNextEnemyStack = new NextEnemyStackSelect(this);
    SelectEnemy selectRandomEnemy = new RandomSelectEnemy(this);
    SelectEnemy selectLastSeenEnemy = new LastScannedSelectEnemy(this);

    // Add the movement object of this module
    Movement movement = new HeadOnRammingMovement(bot);

}