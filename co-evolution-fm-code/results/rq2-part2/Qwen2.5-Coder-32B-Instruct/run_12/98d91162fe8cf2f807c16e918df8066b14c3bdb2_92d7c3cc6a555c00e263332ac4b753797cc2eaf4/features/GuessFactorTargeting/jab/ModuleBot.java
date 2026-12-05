package jab;

import jab.targeting.GuessFactorTargeting;
import jab.module.Module;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        this.targeting = new GuessFactorTargeting(this);
    }
}