package jab;

import jab.selectEnemy.LastScannedSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
}