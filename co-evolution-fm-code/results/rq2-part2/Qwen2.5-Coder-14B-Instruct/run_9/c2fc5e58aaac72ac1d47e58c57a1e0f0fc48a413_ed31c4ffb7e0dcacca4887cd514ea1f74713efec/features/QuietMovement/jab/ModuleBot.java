package jab;

import jab.module.Movement;

public class ModuleBot extends Module {
    Movement selectedMovement = new QuietMovement(this);
}