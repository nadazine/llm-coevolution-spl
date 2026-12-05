package jab;

import jab.movement.BasicMovement;
import jab.gun.CeaseFireGun;

public class ModuleBot {
    BasicMovement movement;
    CeaseFireGun gun;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.gun = new CeaseFireGun(this);
    }
}