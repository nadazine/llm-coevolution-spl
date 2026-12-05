package jab;

import jab.module.CeaseFireGun;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Gun gun = new CeaseFireGun();
}