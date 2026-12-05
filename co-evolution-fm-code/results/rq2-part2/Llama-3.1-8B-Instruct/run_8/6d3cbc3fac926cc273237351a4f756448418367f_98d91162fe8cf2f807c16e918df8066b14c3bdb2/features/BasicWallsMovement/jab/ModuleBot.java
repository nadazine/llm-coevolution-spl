package jab;

import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement;

    public ModuleBot() {
        movement = new BasicWallsMovement(this);
    }

}