package jab;

import jab.module.Module;
import jab.targeting.RandomTargeting;

public class ModuleBot extends Module {
    public RandomTargeting randomTargeting = new RandomTargeting(this);
}