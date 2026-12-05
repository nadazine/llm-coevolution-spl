package jab;

import jab.module.Module;
import jab.radar.SpinningRadar;
import jab.radar.TheInfinityLockRadar;
import jab.radar.WidthLock;
import jab.radar.TurnMultiplierLock;
import jab.radar.LazyLock;
import jab.radar.SpotlightLock;
import jab.radar.FancyRadar;
import jab.radar.FactorLock;

public class ModuleBot extends Module {
    Radar radar;

    public ModuleBot() {
        radar = new SpinningRadar(this);
    }

    // Other methods remain unchanged
}