package jab;

import jab.module.Module;
import jab.module.Targeting;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {
    Targeting selectedTargeting = new GuessFactorTargeting(this);
}