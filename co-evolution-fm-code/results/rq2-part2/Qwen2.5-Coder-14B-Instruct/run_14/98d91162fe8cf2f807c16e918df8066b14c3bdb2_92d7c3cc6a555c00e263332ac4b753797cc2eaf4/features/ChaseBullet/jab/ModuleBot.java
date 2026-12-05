package features.ChaseBullet.jab;

import features.ChaseBullet.jab.gun.ChaseBullet;
import features.Module/jab.Module;

public class ModuleBot extends Module {
    Gun gun = new ChaseBullet(this);
}