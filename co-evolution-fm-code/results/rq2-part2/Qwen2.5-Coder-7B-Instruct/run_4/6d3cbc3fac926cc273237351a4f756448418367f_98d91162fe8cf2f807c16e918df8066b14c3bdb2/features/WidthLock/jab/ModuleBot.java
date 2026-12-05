package jab;

import jab.movement.BasicMovement;
import jab.radar.WidthLock;

public class ModuleBot {
    BasicMovement movement;
    WidthLock radar;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.radar = new WidthLock(this);
    }
}