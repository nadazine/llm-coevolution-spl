package jab;

import jab.module.StrongestSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this);
}