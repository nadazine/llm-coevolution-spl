package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.radar.FancyRadar;

public class ModuleBot extends Module {
    Radar radar;
    
    public ModuleBot() {
        this.radar = new FancyRadar();
        // Initialize other components
    }
}