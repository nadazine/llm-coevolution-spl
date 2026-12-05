package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.radar.TurnMultiplierLock;

public class ModuleBot extends Module {
    Radar radar;
    
    public ModuleBot() {
        this.radar = new TurnMultiplierLock();
        // Initialize other components
    }
}