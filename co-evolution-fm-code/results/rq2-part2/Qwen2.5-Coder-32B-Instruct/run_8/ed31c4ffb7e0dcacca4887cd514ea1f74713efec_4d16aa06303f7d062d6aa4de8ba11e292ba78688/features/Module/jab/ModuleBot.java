package jab;

import jab.module.Module;
import jab.module.Radar;

public class ModuleBot extends Module {
    
    public ModuleBot() {
        super();
        // Default radar, can be changed based on feature selection
        radar = new SpinningRadar(this);
        
        // Example of possible feature selection
        // radar = new TheInfinityLockRadar(this);
        // radar = new WidthLock(this);
        // radar = new TurnMultiplierLock(this);
        // radar = new LazyLock(this);
        // radar = new SpotlightLock(this);
        // radar = new FancyRadar(this);
        // radar = new FactorLock(this);
        // radar = new MouseRadar(this);
    }
}