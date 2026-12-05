package jab;
import jab.module.Module;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Example selection of a default select enemy strategy
        selectedSelectEnemy = new WeakestSelectEnemy(this);
    }

    public void selectEnemy() {
        selectedSelectEnemy.select();
    }
}