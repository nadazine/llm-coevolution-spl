package jab;

import jab.module.Module;
import jab.targeting.NoTargeting;

public class ModuleBot extends Module {
    public NoTargeting noTargeting = new NoTargeting(this);
}