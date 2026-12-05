package jab;

import jab.radar.TheInfinityLockRadar;
import jab.radar.WidthLock;
import jab.radar.TurnMultiplierLock;
import jab.radar.LazyLock;
import jab.radar.SpotlightLock;
import jab.radar.FancyRadar;
import jab.radar.FactorLock;
import robocode.Robot;

public class ModuleBot extends Module {

    // Radar can be one of the new radar features or any previous one
    private Radar radar;

    public ModuleBot(Robot bot) {
        super(bot);
        // Initialize radar to one of the new features, for example, TheInfinityLockRadar
        this.radar = new TheInfinityLockRadar(this);
    }

    @Override
    public void execute() {
        radar.execute();
        // Other parts of the ModuleBot's execute method
    }

    // Optionally, you can provide methods to set the radar dynamically
    public void setRadar(Radar radar) {
        this.radar = radar;
    }
}