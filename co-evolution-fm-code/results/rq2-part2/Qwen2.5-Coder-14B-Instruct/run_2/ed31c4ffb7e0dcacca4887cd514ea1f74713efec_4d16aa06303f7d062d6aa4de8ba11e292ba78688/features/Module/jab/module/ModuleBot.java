package jab;

import jab.module.Radar;
import jab.module.Module;
import jab.module.SpinningRadar;
import jab.module.TheInfinityLockRadar;
import jab.module.WidthLock;
import jab.module.TurnMultiplierLock;
import jab.module.LazyLock;
import jab.module.SpotlightLock;
import jab.module.FancyRadar;
import jab.module.FactorLock;

public class ModuleBot extends Module {
    Radar radar;

    public ModuleBot() {
        // Select the radar based on feature configuration or user choice
        if (selectedRadar.equals("SpinningRadar")) {
            radar = new SpinningRadar(this);
        } else if (selectedRadar.equals("TheInfinityLockRadar")) {
            radar = new TheInfinityLockRadar(this);
        } else if (selectedRadar.equals("WidthLock")) {
            radar = new WidthLock(this);
        } else if (selectedRadar.equals("TurnMultiplierLock")) {
            radar = new TurnMultiplierLock(this);
        } else if (selectedRadar.equals("LazyLock")) {
            radar = new LazyLock(this);
        } else if (selectedRadar.equals("SpotlightLock")) {
            radar = new SpotlightLock(this);
        } else if (selectedRadar.equals("FancyRadar")) {
            radar = new FancyRadar(this);
        } else if (selectedRadar.equals("FactorLock")) {
            radar = new FactorLock(this);
        } else {
            radar = new SpinningRadar(this); // Default radar
        }
    }
}