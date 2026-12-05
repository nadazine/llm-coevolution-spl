package jab;

import jab.module.Module;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {

    private SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);

}