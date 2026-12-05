package jab;

import features.StrongestSelectEnemy.jab.selectEnemy.StrongestSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this);
}