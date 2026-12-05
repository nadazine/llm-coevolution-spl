package jab;

import jab.module.Targeting;

public class ModuleBot extends Module {
    Targeting targeting = new GuessFactorTargeting(this);
}