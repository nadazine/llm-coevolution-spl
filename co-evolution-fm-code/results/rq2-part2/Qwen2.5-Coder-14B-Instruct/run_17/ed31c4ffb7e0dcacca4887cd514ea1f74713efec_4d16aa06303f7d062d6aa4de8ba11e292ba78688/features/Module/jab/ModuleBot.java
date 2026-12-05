package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.module.radar.SpinningRadar;
import jab.module.radar.TheInfinityLockRadar;
import jab.module.radar.WidthLock;
import jab.module.radar.TurnMultiplierLock;
import jab.module.radar.LazyLock;
import jab.module.radar.SpotlightLock;
import jab.module.radar.FancyRadar;
import jab.module.radar.FactorLock;
import jab.module.MouseRadar;
import jab.module.Radar;

public class ModuleBot extends Module {

    Radar selectedRadar = new SpinningRadar(this);

    public ModuleBot() {
        // Constructor implementation
    }

    public void setRadar(Radar radar) {
        this.selectedRadar = radar;
    }

    public void scanRadar() {
        selectedRadar.scan();
    }

}