package jab;

import robocode.Robot;
import jab.module.Radar;
import jab.radar.SpinningRadar;
import jab.radar.TheInfinityLockRadar;
import jab.radar.WidthLock;
import jab.radar.TurnMultiplierLock;
import jab.radar.LazyLock;
import jab.radar.SpotlightLock;
import jab.radar.FancyRadar;
import jab.radar.FactorLock;
import jab.radar.MouseRadar;

public class ModuleBot extends Robot {

    Radar selectedRadar;

    public ModuleBot() {
        // Default radar can be set here, or it can be set dynamically
        selectedRadar = new SpinningRadar(this);
    }

    public void run() {
        while (true) {
            selectedRadar.scan();
            execute();
        }
    }

    public void setRadar(Radar radar) {
        this.selectedRadar = radar;
    }
}