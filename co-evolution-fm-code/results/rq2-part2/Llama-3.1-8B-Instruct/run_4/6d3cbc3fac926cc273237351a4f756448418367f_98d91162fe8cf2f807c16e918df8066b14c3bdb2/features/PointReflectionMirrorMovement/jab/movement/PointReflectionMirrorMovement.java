package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class PointReflectionMirrorMovement implements Movement {

    private Module bot;

    public PointReflectionMirrorMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Point reflection mirror movement logic here
    }

}