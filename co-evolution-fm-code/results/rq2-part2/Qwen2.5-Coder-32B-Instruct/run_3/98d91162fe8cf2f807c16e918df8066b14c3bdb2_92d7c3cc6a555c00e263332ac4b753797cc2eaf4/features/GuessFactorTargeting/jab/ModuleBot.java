package jab;

import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {
    Targeting selectedTargeting = new GuessFactorTargeting(this);
}