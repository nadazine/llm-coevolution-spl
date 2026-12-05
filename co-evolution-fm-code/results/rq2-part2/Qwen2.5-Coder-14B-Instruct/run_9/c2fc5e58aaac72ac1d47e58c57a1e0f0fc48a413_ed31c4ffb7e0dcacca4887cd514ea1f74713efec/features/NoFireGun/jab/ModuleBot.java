package jab;

import jab.module.Gun;

public class ModuleBot extends Module {
    Gun selectedGun = new NoFireGun(this);
}