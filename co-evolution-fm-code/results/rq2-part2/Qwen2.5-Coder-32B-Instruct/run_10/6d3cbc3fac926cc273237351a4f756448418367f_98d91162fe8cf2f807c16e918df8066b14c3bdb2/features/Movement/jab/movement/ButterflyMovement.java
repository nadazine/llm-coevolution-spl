package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

import java.util.Random;

public class ButterflyMovement extends Movement {

    private final Random random = new Random();

    public ButterflyMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement butterfly movement logic
        bot.setAhead(random.nextInt(200) - 100);
        bot.setTurnRight(random.nextInt(180) - 90);
    }

}