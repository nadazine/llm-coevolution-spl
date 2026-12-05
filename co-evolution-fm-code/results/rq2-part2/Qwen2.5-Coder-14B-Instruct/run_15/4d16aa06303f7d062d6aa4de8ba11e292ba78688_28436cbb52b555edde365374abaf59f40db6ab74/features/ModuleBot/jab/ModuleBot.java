package jab;

import jab.selectEnemy.WeakestSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new WeakestSelectEnemy(this);

    public ModuleBot() {
        this.selectedSelectEnemy = new StrongestSelectEnemy(this);
    }
}