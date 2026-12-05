package jab;

import jab.module.Module;
import jab.radar.TheInfinityLockRadar;
import jab.radar.WidthLock;
import jab.radar.TurnMultiplierLock;
import jab.radar.LazyLock;
import jab.radar.SpotlightLock;
import jab.radar.FancyRadar;
import jab.radar.FactorLock;

public class ModuleBot extends Module {
    Radar selectedRadar;

    public ModuleBot() {
        // Initialize selectedRadar based on feature configuration
    }

    public void update() {
        selectedRadar.updateRadar();
        // Other bot update logic
    }
}