package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

import java.util.Random;

public class StopAndGoMovement extends Movement {

    private final Random random = new Random();

    public StopAndGoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement stop-and-go movement logic
        if (random.nextBoolean()) {
            bot.setAhead(100);
        } else {
            bot.stop();
        }
    }

}