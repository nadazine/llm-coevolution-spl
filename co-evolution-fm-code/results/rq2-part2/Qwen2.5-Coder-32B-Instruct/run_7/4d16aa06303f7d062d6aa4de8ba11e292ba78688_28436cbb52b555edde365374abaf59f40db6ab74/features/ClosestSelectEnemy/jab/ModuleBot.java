package jab;

import jab.module.SelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new WeakestSelectEnemy(this); // Or another valid option
}