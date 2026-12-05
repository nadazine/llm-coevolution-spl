package jab.predictive;

import jab.module.Module;

public class ModuleBot extends Module {
    Targeting predictiveTargeting = new PredictiveTargeting(this);
}