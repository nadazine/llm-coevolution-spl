package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class MinimumRiskMovement implements Movement {

    private Module bot;

    public MinimumRiskMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Minimum risk movement logic here
    }

}