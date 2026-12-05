package jab;

import jab.movement.NoMovement;

public class ModuleBot extends Module {
    Movement movement = new NoMovement(this);
}