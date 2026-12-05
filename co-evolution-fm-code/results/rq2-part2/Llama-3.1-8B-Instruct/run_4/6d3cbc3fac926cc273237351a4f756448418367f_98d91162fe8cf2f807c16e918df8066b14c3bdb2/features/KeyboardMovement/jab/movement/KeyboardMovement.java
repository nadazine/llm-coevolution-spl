package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class KeyboardMovement implements Movement {

    private Module bot;

    public KeyboardMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Keyboard movement logic here
    }

}