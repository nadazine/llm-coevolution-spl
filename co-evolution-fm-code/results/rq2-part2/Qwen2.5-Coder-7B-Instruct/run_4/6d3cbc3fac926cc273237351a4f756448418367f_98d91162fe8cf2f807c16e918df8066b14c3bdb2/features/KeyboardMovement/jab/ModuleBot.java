package jab;

import jab.movement.BasicMovement;
import jab.movement.KeyboardMovement;

public class ModuleBot {
    BasicMovement movement;
    KeyboardMovement keyboardMovement;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.keyboardMovement = new KeyboardMovement(this);
    }
}