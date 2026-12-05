package jab;

import jab.selectEnemy.LastScannedSelectEnemy;
import jab.selectEnemy.LeaderSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Initialize selectedSelectEnemy based on feature configuration
        String selectEnemyType = getProperty("selectEnemyType");
        switch (selectEnemyType) {
            case "LastScannedSelectEnemy":
                selectedSelectEnemy = new LastScannedSelectEnemy(this);
                break;
            case "StrongestSelectEnemy":
                selectedSelectEnemy = new StrongestSelectEnemy(this);
                break;
            case "WeakestSelectEnemy":
                selectedSelectEnemy = new WeakestSelectEnemy(this);
                break;
            case "LeaderSelectEnemy":
                selectedSelectEnemy = new LeaderSelectEnemy(this);
                break;
            default:
                selectedSelectEnemy = new WeakestSelectEnemy(this);
                break;
        }
    }

    public void selectEnemy() {
        selectedSelectEnemy.select();
    }
}