package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;

public class DistancePowerGun extends Gun {
    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double distance = bot.radar.getDistance();
        // Implement power based on distance
    }
}