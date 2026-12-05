package jab;

import jab.movement.NoMovement;
import jab.module.Module;

public class ModuleBot extends Module {
    Movement movement = new NoMovement(this);
}