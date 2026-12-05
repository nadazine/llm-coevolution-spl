package jab;

import jab.module.Module;
import jab.targeting.AngularTargeting;

public class ModuleBot extends Module {
    public AngularTargeting angularTargeting = new AngularTargeting(this);
}