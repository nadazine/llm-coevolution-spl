package jab;

import jab.movement.*;

default class ModuleBot extends Module {
  Movement movement = new NoMovement(this);
}