package jab;

import jab.module.Module;
import jab.targeting.PredictiveTargeting;

public class ModuleBot extends Module {
    public PredictiveTargeting predictiveTargeting = new PredictiveTargeting(this);
}