package jab;

import jab.selectEnemy.SelectEnemy;

public class ModuleBot extends Module {

    SelectEnemy selectEnemy;
    
    public ModuleBot() {
        super();
        this.selectEnemy = new ClosestSelectEnemy(this);
    }
}