package jab.patternMatchingGun;

import jab.module.Module;

public class ModuleBot extends Module {
    Targeting patternMatchingGunTargeting = new PatternMatchingGunTargeting(this);
}