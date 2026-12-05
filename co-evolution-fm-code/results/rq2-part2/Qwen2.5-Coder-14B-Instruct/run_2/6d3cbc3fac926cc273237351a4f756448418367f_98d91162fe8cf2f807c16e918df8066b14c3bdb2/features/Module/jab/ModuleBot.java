package jab;

import jab.module.Module;
import jab.movement.Movement;

public class ModuleBot extends Module {
    Movement selectedMovement = new NoMovement(this);
}