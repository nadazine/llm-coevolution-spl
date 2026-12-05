package jab;

import jab.module.Module;
import jab.targeting.MouseTargeting;

public class ModuleBot extends Module {
    public MouseTargeting mouseTargeting = new MouseTargeting(this);
}