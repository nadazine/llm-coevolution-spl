package jab;

import jab.module.Module;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        String selectEnemyType = System.getProperty("selectEnemy", "WeakestSelectEnemy");
        switch (selectEnemyType) {
            case "LastScannedSelectEnemy":
                selectedSelectEnemy = new jab.selectEnemy.LastScannedSelectEnemy(this);
                break;
            case "WeakestSelectEnemy":
                selectedSelectEnemy = new jab.selectEnemy.WeakestSelectEnemy(this);
                break;
            case "StrongestSelectEnemy":
                selectedSelectEnemy = new jab.selectEnemy.StrongestSelectEnemy(this);
                break;
            case "LeaderSelectEnemy":
                selectedSelectEnemy = new jab.selectEnemy.LeaderSelectEnemy(this);
                break;
            default:
                throw new IllegalArgumentException("Invalid selectEnemy type: " + selectEnemyType);
        }
    }

    @Override
    public void selectEnemy() {
        selectedSelectEnemy.select();
    }

}