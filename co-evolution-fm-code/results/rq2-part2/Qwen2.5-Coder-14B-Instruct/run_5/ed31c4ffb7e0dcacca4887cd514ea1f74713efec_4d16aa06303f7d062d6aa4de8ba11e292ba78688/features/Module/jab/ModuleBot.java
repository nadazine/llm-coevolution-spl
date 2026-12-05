package jab;

import jab.module.radar.*;

public class ModuleBot extends Module {

    Radar radar;

    public ModuleBot() {
        // Default radar setup
        radar = new SpinningRadar(this);
    }

    public void setRadar(Radar newRadar) {
        radar = newRadar;
    }

    public void scan() {
        radar.scan();
    }

    public void lock() {
        radar.lock();
    }
}