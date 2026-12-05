package jab.gun;

import jab.module.Gun;
import jab.module.Module;

public class NoFireGun extends Gun {

  public NoFireGun(Module bot) {
    super(bot);
  }

  @Override
  public void fire() {
    // Do nothing because it won't fire
  }

}