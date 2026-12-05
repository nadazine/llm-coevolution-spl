package jab;

import jab.module.Radar;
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
        // Instantiate the desired radar here
        selectedRadar = new TheInfinityLockRadar();
        // You can change this to any other radar implementation
    }

    public void radarScan() {
        selectedRadar.scan();
    }
}