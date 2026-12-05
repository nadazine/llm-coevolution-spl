package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.radar.SpinningRadar;

public class ModuleBot extends Module {
    Radar radar;
    
    public ModuleBot() {
        this.radar = new SpinningRadar();
        // Initialize other components
    }
}