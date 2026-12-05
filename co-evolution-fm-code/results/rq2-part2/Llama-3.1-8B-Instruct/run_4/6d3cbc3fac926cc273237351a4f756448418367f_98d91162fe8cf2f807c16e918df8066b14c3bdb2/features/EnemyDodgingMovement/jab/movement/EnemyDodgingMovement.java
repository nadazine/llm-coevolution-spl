package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class EnemyDodgingMovement implements Movement {

    private Module bot;

    public EnemyDodgingMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Enemy dodging movement logic here
    }

}