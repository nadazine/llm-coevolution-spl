package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

import java.util.Random;

public class BasicRandomMovement extends Movement {

    private final Random random = new Random();

    public BasicRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic random movement logic
        bot.setAhead(random.nextInt(300));
        bot.setTurnRight(random.nextInt(360));
    }

}