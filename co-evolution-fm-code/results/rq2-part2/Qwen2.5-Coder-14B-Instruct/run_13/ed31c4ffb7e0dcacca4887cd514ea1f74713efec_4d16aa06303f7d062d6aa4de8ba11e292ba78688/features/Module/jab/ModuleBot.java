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
import jab.radar.MouseRadar;

public class ModuleBot extends Module {

    public ModuleBot() {
        // Initialize the radar features
        this.radar = new SpinningRadar(this);

        // Add new radar features
        this.theInfinityLockRadar = new TheInfinityLockRadar(this);
        this.widthLock = new WidthLock(this);
        this.turnMultiplierLock = new TurnMultiplierLock(this);
        this.lazyLock = new LazyLock(this);
        this.spotlightLock = new SpotlightLock(this);
        this.fancyRadar = new FancyRadar(this);
        this.factorLock = new FactorLock(this);
        this.mouseRadar = new MouseRadar(this);
    }

    // Add new radar feature variables
    private Radar theInfinityLockRadar;
    private Radar widthLock;
    private Radar turnMultiplierLock;
    private Radar lazyLock;
    private Radar spotlightLock;
    private Radar fancyRadar;
    private Radar factorLock;
    private Radar mouseRadar;
}