package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.radar.WidthLock;

public class ModuleBot extends Module {
    Radar radar;
    
    public ModuleBot() {
        this.radar = new WidthLock();
        // Initialize other components
    }
}