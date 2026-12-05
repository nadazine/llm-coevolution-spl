package jab;

import jab.module.Module;
import jab.targeting.PatternMatching;

public class ModuleBot extends Module {
    public PatternMatching patternMatching = new PatternMatching(this);
}