package jab;

import jab.gun.CeaseFireGun;
import jab.gun.MouseClickGun;

public class ModuleBot extends Module {
    Gun gun = new CeaseFireGun(this);
    Gun mouseClickGun = new MouseClickGun(this);
}