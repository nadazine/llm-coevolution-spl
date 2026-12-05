package jab;

import jab.module.Module;
import jab.targeting.BulletShielding;

public class ModuleBot extends Module {
    public BulletShielding bulletShielding = new BulletShielding(this);
}