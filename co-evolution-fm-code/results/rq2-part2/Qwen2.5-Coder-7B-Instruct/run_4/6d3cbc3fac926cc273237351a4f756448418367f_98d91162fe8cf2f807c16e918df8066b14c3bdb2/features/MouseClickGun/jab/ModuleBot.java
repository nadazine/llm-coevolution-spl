package jab;

import jab.movement.BasicMovement;
import jab.gun.MouseClickGun;

public class ModuleBot {
    BasicMovement movement;
    MouseClickGun gun;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.gun = new MouseClickGun(this);
    }
}