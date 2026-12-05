package jab;

import jab.movement.BasicMovement;
import jab.radar.FancyRadar;

public class ModuleBot {
    BasicMovement movement;
    FancyRadar radar;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.radar = new FancyRadar(this);
    }
}