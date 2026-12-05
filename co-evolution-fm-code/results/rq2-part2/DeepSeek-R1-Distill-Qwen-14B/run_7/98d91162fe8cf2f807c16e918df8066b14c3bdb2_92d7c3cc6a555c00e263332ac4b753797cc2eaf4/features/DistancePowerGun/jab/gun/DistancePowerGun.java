package jab.gun;

import jab.module.Gun;

public class DistancePowerGun extends Gun {
    public DistancePowerGun(Module bot) {
        super(bot);
    }

    protected void fire() {
        double distance = bot.radar.getClosestDistance();
        gunPower = Math.min(1.0, Math.max(0.0, (distance - bot.module.width) / (bot.module.width * 2)));
        //fire based on distance
    }
}