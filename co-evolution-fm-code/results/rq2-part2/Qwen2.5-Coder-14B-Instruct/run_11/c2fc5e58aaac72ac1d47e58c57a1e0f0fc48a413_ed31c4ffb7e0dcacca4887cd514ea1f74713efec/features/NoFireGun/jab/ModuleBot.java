package jab;

import jab.module.NoFireGun;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Gun gun = new NoFireGun();
}