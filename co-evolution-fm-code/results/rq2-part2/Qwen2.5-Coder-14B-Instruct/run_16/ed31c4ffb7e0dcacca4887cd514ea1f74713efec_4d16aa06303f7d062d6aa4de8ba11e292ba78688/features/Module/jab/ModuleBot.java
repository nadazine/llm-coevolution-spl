package jab;

import jab.radar.*;
import jab.module.Module;

public class ModuleBot extends Module {

    Radar radar;

    public ModuleBot() {
        // Initialize radar based on selected feature
    }

    public void initRadar(String radarType) {
        switch (radarType) {
            case "SpinningRadar":
                radar = new SpinningRadar(this);
                break;
            case "TheInfinityLockRadar":
                radar = new TheInfinityLockRadar(this);
                break;
            case "WidthLock":
                radar = new WidthLock(this);
                break;
            case "TurnMultiplierLock":
                radar = new TurnMultiplierLock(this);
                break;
            case "LazyLock":
                radar = new LazyLock(this);
                break;
            case "SpotlightLock":
                radar = new SpotlightLock(this);
                break;
            case "FancyRadar":
                radar = new FancyRadar(this);
                break;
            case "FactorLock":
                radar = new FactorLock(this);
                break;
            case "MouseRadar":
                radar = new MouseRadar(this);
                break;
        }
    }

    public void scan() {
        if (radar != null) {
            radar.scan();
        }
    }

}