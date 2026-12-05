package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class RelativeMirrorMovement implements Movement {

    private Module bot;

    public RelativeMirrorMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Relative mirror movement logic here
    }

}