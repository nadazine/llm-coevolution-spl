package jab;

import jab.movement.BasicMovement;
import jab.radar.SpotlightLock;

public class ModuleBot {
    BasicMovement movement;
    SpotlightLock radar;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.radar = new SpotlightLock(this);
    }
}