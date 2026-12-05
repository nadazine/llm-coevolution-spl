package jab;

import jab.movement.BasicMovement;
import jab.radar.MouseRadar;

public class ModuleBot {
    BasicMovement movement;
    MouseRadar radar;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.radar = new MouseRadar(this);
    }
}