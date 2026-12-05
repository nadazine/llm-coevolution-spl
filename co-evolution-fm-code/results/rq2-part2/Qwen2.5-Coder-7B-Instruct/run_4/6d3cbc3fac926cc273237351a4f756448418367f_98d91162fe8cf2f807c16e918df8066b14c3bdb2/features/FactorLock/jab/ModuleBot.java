package jab;

import jab.movement.BasicMovement;
import jab.radar.FactorLock;

public class ModuleBot {
    BasicMovement movement;
    FactorLock radar;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.radar = new FactorLock(this);
    }
}