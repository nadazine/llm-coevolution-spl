package jab;

import jab.module.Module;
import jab.module.Radar;

public class ModuleBot extends Module {
    public ModuleBot() {
        super();
        // Initialize new radar features
        Radar.registerRadar("TheInfinityLockRadar", new TheInfinityLockRadar(this));
        Radar.registerRadar("WidthLock", new WidthLock(this));
        Radar.registerRadar("TurnMultiplierLock", new TurnMultiplierLock(this));
        Radar.registerRadar("LazyLock", new LazyLock(this));
        Radar.registerRadar("SpotlightLock", new SpotlightLock(this));
        Radar.registerRadar("FancyRadar", new FancyRadar(this));
        Radar.registerRadar("FactorLock", new FactorLock(this));
    }
}