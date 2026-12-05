package jab;

import jab.movement.BasicMovement;
import jab.radar.SpinningRadar;

public class ModuleBot {
    BasicMovement movement;
    SpinningRadar radar;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.radar = new SpinningRadar(this);
    }
}