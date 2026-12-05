package jab;

import jab.selectEnemy.WeakestSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new WeakestSelectEnemy(this);
}