package jab;

import jab.module.Module;
import jab.targeting.PatternMatchingGun;

public class ModuleBot extends Module {
    public PatternMatchingGun patternMatchingGun = new PatternMatchingGun(this);
}