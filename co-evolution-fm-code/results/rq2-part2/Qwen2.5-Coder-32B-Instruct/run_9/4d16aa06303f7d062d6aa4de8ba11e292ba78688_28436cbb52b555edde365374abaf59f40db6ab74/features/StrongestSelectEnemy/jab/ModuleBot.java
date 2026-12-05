package jab;

import jab.selectEnemy.StrongestSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this);
}