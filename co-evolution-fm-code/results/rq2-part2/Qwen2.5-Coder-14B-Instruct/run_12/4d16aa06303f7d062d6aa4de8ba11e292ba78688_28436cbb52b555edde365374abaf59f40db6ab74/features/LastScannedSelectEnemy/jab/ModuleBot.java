package jab;
import jab.selectEnemy.LastScannedSelectEnemy;
import jab.module.Module;

public class ModuleBot extends Module {
    LastScannedSelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
    }
}