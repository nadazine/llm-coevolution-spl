package jab;

import jab.targeting.NoTargeting;
import jab.module.Module;

public class ModuleBot extends Module {
    Targeting targeting = new NoTargeting(this);
}