package jab.gun;

import jab.module.Gun;
import jab.module.Module;

public class CeaseFireGun extends Gun {
	public CeaseFireGun(Module bot) {
		super(bot);
	}

	public void fire(){
		bot.bulletPower= 0;
	}
}
