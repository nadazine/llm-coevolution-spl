package jab.patternMatching;

import jab.module.Module;

public class ModuleBot extends Module {
    Targeting patternMatchingTargeting = new PatternMatchingTargeting(this);
}