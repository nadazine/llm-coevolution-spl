package jab.gun;

import jab.module.Gun;
import jab.module.Module;

public class NoFireGun extends Gun {
	public NoFireGun(Module bot) {
		super(bot);
	}

	public void fire(){
		bot.bulletPower= 0;
	}
}
