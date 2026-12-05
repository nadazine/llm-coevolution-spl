package jab.bulletShielding;

import jab.module.Module;

public class ModuleBot extends Module {
    Targeting bulletShieldingTargeting = new BulletShieldingTargeting(this);
}