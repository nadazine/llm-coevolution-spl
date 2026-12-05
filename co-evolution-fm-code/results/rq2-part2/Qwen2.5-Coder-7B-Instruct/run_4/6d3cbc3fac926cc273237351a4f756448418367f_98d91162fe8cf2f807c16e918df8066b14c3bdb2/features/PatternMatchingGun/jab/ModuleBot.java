package jab;

import jab.movement.BasicMovement;
import jab.gun.PatternMatchingGun;

public class ModuleBot {
    BasicMovement movement;
    PatternMatchingGun gun;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.gun = new PatternMatchingGun(this);
    }
}