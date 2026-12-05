package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.radar.TheInfinityLockRadar;

public class ModuleBot extends Module {
    Radar radar;
    
    public ModuleBot() {
        this.radar = new TheInfinityLockRadar();
        // Initialize other components
    }
}