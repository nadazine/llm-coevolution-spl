package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
    Targeting targeting = new GuessFactorTargeting(this);
}