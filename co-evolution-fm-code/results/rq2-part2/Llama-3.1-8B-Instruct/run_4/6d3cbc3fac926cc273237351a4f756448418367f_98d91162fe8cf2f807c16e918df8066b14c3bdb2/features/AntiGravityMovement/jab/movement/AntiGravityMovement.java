package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class AntiGravityMovement implements Movement {

    private Module bot;

    public AntiGravityMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Anti-gravity movement logic here
    }

}