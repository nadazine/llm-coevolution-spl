package jab;

import jab.module.Module;
import jab.module.SelectEnemy;
import jab.selectEnemy.LeaderSelectEnemy;
import jab.selectEnemy.LastScannedSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot(String selectEnemyType) {
        if (selectEnemyType.equals("LeaderSelectEnemy")) {
            selectedSelectEnemy = new LeaderSelectEnemy(this);
        } else if (selectEnemyType.equals("LastScannedSelectEnemy")) {
            selectedSelectEnemy = new LastScannedSelectEnemy(this);
        }
        // Add logic for other selectEnemy types if needed
    }

    public void init(String selectEnemyType) {
        selectedSelectEnemy = new ModuleBot(selectEnemyType);
    }

    public void selectEnemy() {
        if (selectedSelectEnemy != null) {
            selectedSelectEnemy.select();
        }
    }

}