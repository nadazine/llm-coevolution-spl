package jab;

public class ModuleBot extends Module {
    Gun gun = new CeaseFireGun(this);
    SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this);
}