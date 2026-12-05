package jab;

import jab.module.*;

public class ModuleBot extends Module {

    // You can initialize Radar based on feature selection logic here
    private Radar radar;

    public ModuleBot() {
        // Depending on the feature selected, initialize the appropriate Radar
        // this.radar = new SpinningRadar(this);
        // this.radar = new TheInfinityLockRadar(this);
        // this.radar = new WidthLock(this);
        // this.radar = new TurnMultiplierLock(this);
        // this.radar = new LazyLock(this);
        // this.radar = new SpotlightLock(this);
        // this.radar = new FancyRadar(this);
        // this.radar = new FactorLock(this);
        // this.radar = new MouseRadar(this);
    }

    public void radar() {
        if (radar != null) {
            radar.performRadarScan();
        }
    }

    // Other parts of the code...
}