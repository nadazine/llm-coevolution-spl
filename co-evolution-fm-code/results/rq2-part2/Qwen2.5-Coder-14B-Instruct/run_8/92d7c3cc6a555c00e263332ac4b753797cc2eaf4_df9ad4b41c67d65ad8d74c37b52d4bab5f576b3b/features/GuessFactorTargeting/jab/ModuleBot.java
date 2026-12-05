package jab;

import jab.module.Module;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {
    public GuessFactorTargeting guessFactorTargeting = new GuessFactorTargeting(this);
}