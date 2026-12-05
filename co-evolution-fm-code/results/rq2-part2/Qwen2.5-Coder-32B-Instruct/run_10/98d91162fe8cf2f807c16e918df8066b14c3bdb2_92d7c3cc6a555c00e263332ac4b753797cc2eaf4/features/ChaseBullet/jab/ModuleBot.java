package jab;

import jab.module.Gun;
import jab.module.Module;
import jab.gun.ChaseBullet;

public class ModuleBot extends Module {
    Gun selectedGun = new ChaseBullet(this);
}