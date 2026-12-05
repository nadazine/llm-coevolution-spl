package jab.module;

import jab.module.BotInfo;
import jab.module.Movement;
import jab.module.SelectEnemy;
import jab.module.Targeting;

public abstract class Module {
    protected SelectEnemy selectedSelectEnemy;

    public void selectSelectEnemy(SelectEnemy selectEnemy) {
        this.selectedSelectEnemy = selectEnemy;
    }

    public SelectEnemy getSelectedSelectEnemy() {
        return selectedSelectEnemy;
    }

    public abstract void move();

}