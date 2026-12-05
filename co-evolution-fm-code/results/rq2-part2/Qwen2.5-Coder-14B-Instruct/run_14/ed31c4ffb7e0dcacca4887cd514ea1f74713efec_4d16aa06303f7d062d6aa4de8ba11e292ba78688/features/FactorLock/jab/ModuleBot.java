package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.radar.FactorLock;

public class ModuleBot extends Module {
    Radar radar;
    
    public ModuleBot() {
        this.radar = new FactorLock();
        // Initialize other components
    }
}