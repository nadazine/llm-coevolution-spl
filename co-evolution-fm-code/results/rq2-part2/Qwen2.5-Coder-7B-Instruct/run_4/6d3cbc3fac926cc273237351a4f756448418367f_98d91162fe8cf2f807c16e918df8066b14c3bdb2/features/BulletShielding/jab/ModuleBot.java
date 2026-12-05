package jab;

import jab.movement.BasicMovement;
import jab.targeting.BulletShielding;

public class ModuleBot {
    BasicMovement movement;
    BulletShielding targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new BulletShielding(this);
    }
}