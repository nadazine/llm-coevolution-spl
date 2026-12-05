package jab;

import jab.module.Movement;
import jab.movement.BasicWallsMovement; // example specific import

public class ModuleBot extends Module {
    Movement selectedMovement = new BasicWallsMovement();
    // Default movement set to BasicWallsMovement, replace as necessary with another movement type
}