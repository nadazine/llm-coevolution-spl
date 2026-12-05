package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    // Other features...

    // New targeting features
    public Targeting targeting;
    
    public ModuleBot() {
        targeting = new CircularTargeting(this);
        // Other initializations...
    }
}