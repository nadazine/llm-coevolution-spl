package jab;

import jab.module.Module;
import jab.module.radar.*;

public class ModuleBot extends Module {
    public ModuleBot() {
        // Existing initialization
        setRadar(new SpinningRadar());
        // Add options for new radars
    }
}