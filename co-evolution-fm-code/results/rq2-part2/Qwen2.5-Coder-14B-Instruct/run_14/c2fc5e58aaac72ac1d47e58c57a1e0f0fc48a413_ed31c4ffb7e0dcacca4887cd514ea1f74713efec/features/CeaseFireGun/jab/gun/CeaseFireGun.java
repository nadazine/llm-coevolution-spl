package jab.gun;

import jab.module.Gun;
import jab.module.Module;

public class CeaseFireGun extends Gun {

  public CeaseFireGun(Module bot) {
    super(bot);
  }

  @Override
  public void fire() {
    // Fire only once
    if (!bot.fired) {
      bot.fire();
      bot.fired = true;
    }
  }

}