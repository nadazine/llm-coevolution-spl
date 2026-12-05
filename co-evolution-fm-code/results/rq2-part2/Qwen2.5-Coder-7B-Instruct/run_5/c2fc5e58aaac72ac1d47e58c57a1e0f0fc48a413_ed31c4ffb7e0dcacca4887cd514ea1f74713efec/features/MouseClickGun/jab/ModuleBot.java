package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Gun gun = new CeaseFireGun();
}