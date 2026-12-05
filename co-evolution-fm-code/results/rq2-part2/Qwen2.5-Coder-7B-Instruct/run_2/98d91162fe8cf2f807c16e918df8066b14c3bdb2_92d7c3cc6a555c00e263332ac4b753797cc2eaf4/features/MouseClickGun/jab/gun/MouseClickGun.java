package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class MouseClickGun extends Gun {
    public MouseClickGun(Module bot) {
        super(bot);
    }

    public void shoot() {
        // Simulate mouse click-based shooting logic
        // Here, we will aim at a random enemy for simplicity
        BotInfo target = null;
        for (BotInfo enemy : bot.botsInfo.values()) {
            if (!enemy.teammate) {
                target = enemy;
                break;
            }
        }
        if (target != null) {
            bot.turnGun(bot.getHeadingRadians() - target.heading);
            bot.fire(3); // Simulated firing power
        }
    }
}