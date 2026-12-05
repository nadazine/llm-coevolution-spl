package jab;

import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {
    Targeting targeting = new GuessFactorTargeting(this);
}