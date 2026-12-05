package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class NoMovement extends Movement {

  public NoMovement(Module bot) {
    super(bot);
  }

  public void move() {
    // Do nothing because it won't move
  }

}