package jab;

import jab.module.Module;
import jab.targeting.AreaTargeting;

public class ModuleBot extends Module {
    public AreaTargeting areaTargeting = new AreaTargeting(this);
}