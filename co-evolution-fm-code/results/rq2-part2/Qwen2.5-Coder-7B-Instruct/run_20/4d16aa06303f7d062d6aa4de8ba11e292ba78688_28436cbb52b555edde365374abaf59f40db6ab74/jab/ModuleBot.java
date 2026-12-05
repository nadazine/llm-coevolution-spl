package jab;

import jab.module.BulletInfoEnemy;
import jab.selectEnemy.SelectEnemy;

public class ModuleBot {

    private SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        selectedSelectEnemy = new LeaderSelectEnemy(this);
    }

    public void update(BulletInfoEnemy bullet) {
        ((LastScannedSelectEnemy) selectedSelectEnemy).update(bullet);
    }

    public void setSelectEnemy(SelectEnemy selectedSelectEnemy) {
        this.selectedSelectEnemy = selectedSelectEnemy;
    }
}