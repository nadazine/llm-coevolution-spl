package jab;

import jab.movement.BasicMovement;
import jab.radar.LazyLock;

public class ModuleBot {
    BasicMovement movement;
    LazyLock radar;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.radar = new LazyLock(this);
    }
}