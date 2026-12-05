package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Constructor logic can be defined here
    }

    public void initSelectEnemy(String selectEnemyType) {
        switch (selectEnemyType) {
            case "LastScannedSelectEnemy":
                selectedSelectEnemy = new LastScannedSelectEnemy(this);
                break;
            case "WeakestSelectEnemy":
                selectedSelectEnemy = new WeakestSelectEnemy(this);
                break;
            case "StrongestSelectEnemy":
                selectedSelectEnemy = new StrongestSelectEnemy(this);
                break;
            case "LeaderSelectEnemy":
                selectedSelectEnemy = new LeaderSelectEnemy(this);
                break;
        }
    }

    public void selectEnemy() {
        if (selectedSelectEnemy != null) {
            selectedSelectEnemy.select();
        }
    }
}